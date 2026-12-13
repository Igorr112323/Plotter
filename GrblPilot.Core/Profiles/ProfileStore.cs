using System.Text.Json;

namespace GrblPilot.Profiles;

/// <summary>
/// Хранилище калибровок: один JSON-файл на калибровку в %AppData%\GrblPilot\profiles.
/// Отдельные файлы — чтобы правка одной калибровки не задевала остальные.
/// </summary>
public sealed class ProfileStore
{
    private static readonly JsonSerializerOptions JsonOptions = new()
    {
        WriteIndented = true,
        Encoder = System.Text.Encodings.Web.JavaScriptEncoder.UnsafeRelaxedJsonEscaping
    };

    public ProfileStore(string? directory = null)
    {
        FolderPath = directory ?? Path.Combine(
            Environment.GetFolderPath(Environment.SpecialFolder.ApplicationData),
            "GrblPilot", "profiles");
        System.IO.Directory.CreateDirectory(FolderPath);
    }

    public string FolderPath { get; }

    /// <summary>Прочитать калибровки. Ничего не создаёт и не меняет.</summary>
    public List<CalibrationProfile> LoadAll()
    {
        var result = new List<CalibrationProfile>();
        foreach (var file in System.IO.Directory.EnumerateFiles(FolderPath, "*.json"))
        {
            try
            {
                var profile = JsonSerializer.Deserialize<CalibrationProfile>(
                    File.ReadAllText(file), JsonOptions);
                if (profile is not null) result.Add(profile);
            }
            catch
            {
                // повреждённый файл не должен ронять программу
            }
        }
        return result.OrderByDescending(p => p.UpdatedAt).ThenBy(p => p.Name).ToList();
    }

    public void Save(CalibrationProfile profile)
    {
        profile.UpdatedAt = DateTime.Now.ToString("yyyy-MM-dd HH:mm");
        var path = PathFor(profile.Id);
        var tmp = path + ".tmp";
        File.WriteAllText(tmp, JsonSerializer.Serialize(profile, JsonOptions));
        File.Move(tmp, path, overwrite: true);
    }

    public void Delete(CalibrationProfile profile)
    {
        var path = PathFor(profile.Id);
        if (File.Exists(path)) File.Delete(path);
    }

    private string PathFor(string id)
    {
        foreach (var c in Path.GetInvalidFileNameChars()) id = id.Replace(c, '_');
        return Path.Combine(FolderPath, id + ".json");
    }
}
