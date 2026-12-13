using System.IO;
using System.Text.Json;

namespace GrblPilot.Profiles;

/// <summary>
/// Хранилище профилей: отдельные JSON-файлы в %AppData%\GrblPilot\profiles.
/// Каждый профиль — свой файл, поэтому калибровка одного не задевает другие.
/// </summary>
public sealed class ProfileStore
{
    private readonly string _dir;
    private static readonly JsonSerializerOptions JsonOptions = new()
    {
        WriteIndented = true,
        Encoder = System.Text.Encodings.Web.JavaScriptEncoder.UnsafeRelaxedJsonEscaping
    };

    public ProfileStore(string? directory = null)
    {
        _dir = directory ?? Path.Combine(
            Environment.GetFolderPath(Environment.SpecialFolder.ApplicationData),
            "GrblPilot", "profiles");
        System.IO.Directory.CreateDirectory(_dir);
    }

    public string FolderPath => _dir;

    /// <summary>
    /// Прочитать профили. <paramref name="ensureDefaults"/> = false — не создавать
    /// отсутствующие A4/тетрадь (нужно, чтобы удалённый профиль не «воскресал»).
    /// </summary>
    public List<CalibrationProfile> LoadAll(bool ensureDefaults = true)
    {
        var result = new List<CalibrationProfile>();
        foreach (var file in System.IO.Directory.EnumerateFiles(_dir, "*.json"))
        {
            try
            {
                var text = File.ReadAllText(file);
                var profile = JsonSerializer.Deserialize<CalibrationProfile>(text, JsonOptions);
                if (profile is not null) result.Add(profile);
            }
            catch
            {
                // повреждённый файл не должен ронять программу
            }
        }

        if (!ensureDefaults) return result.OrderBy(p => p.Kind).ThenBy(p => p.Name).ToList();

        // при первом запуске гарантируем базовые профили: A4 и тетрадный лист
        if (result.Count == 0 || result.All(p => p.Kind != ProfileKind.A4))
        {
            var a4 = new CalibrationProfile { Name = "A4 — стандартный", Kind = ProfileKind.A4 };
            Save(a4);
            result.Add(a4);
        }
        if (result.Count == 0 || result.All(p => p.Kind != ProfileKind.Notebook))
        {
            var nb = new CalibrationProfile { Name = "Тетрадный лист", Kind = ProfileKind.Notebook };
            Save(nb);
            result.Add(nb);
        }

        return result.OrderBy(p => p.Kind).ThenBy(p => p.Name).ToList();
    }

    public void Save(CalibrationProfile profile)
    {
        profile.UpdatedAt = DateTime.Now.ToString("yyyy-MM-dd HH:mm");
        var path = PathFor(profile.Id);
        var json = JsonSerializer.Serialize(profile, JsonOptions);
        var tmp = path + ".tmp";
        File.WriteAllText(tmp, json);
        File.Move(tmp, path, overwrite: true);
    }

    public void Delete(CalibrationProfile profile)
    {
        var path = PathFor(profile.Id);
        if (File.Exists(path)) File.Delete(path);
    }

    private string PathFor(string id) => Path.Combine(_dir, Sanitize(id) + ".json");

    private static string Sanitize(string name)
    {
        foreach (var c in Path.GetInvalidFileNameChars()) name = name.Replace(c, '_');
        return name;
    }
}
