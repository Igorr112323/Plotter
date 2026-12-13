using Microsoft.Win32;
using System;
using System.Collections.Generic;
using System.Diagnostics;
using System.Globalization;
using System.IO;
using System.Linq;
using System.Reflection;
using System.Text;
using System.Threading.Tasks;
using System.Windows;
using System.Windows.Controls;
using System.Windows.Data;
using System.Windows.Documents;
using System.Windows.Input;
using System.Windows.Media;
using System.Windows.Media.Imaging;

namespace Handwriting_Generator
{
    /// <summary>
    /// Interaction logic for TextRenderingWindow.xaml
    /// </summary>
    public partial class TextRenderingWindow : Window
    {
        Font selectedFont = null;
        TextRenderer renderer = null;
        int curPreviewPage = 0;
        bool isPreviewPanning;
        Point previewPanStartPoint;
        double previewPanStartHorizontalOffset;
        double previewPanStartVerticalOffset;
        Cursor previewCursorBeforePan;

        public TextRenderingWindow()
        {
            InitializeComponent();
            try
            {
                selectedFont = LoadBuiltInFont();
            }
            catch (Exception)
            {
                // Keep the editor usable if the embedded sample cannot be prepared.
                selectedFont = null;
            }
            UpdatePreview();
            PresetsComboBox.SelectedIndex = 0;
        }

        private Font LoadBuiltInFont()
        {
            string cacheDirectory = Path.Combine(
                Environment.GetFolderPath(Environment.SpecialFolder.LocalApplicationData), "Рукопись");
            Directory.CreateDirectory(cacheDirectory);

            string cachePath = Path.Combine(cacheDirectory, "default-handwriting-v2.hfs");
            string previousDirectory = Environment.CurrentDirectory;
            try
            {
                // Font.Load and Font.Save use a temporary folder relative to the current directory.
                // Keep their working files in the user's writable cache, never beside the installed EXE.
                Environment.CurrentDirectory = cacheDirectory;

                if (File.Exists(cachePath))
                {
                    try
                    {
                        return new Font(cachePath);
                    }
                    catch (Exception)
                    {
                        File.Delete(cachePath);
                    }
                }

                string formsDirectory = Path.Combine(Path.GetTempPath(), "RukopisForms-" + Guid.NewGuid().ToString("N"));
                Directory.CreateDirectory(formsDirectory);
                try
                {
                    FontCreator creator = new FontCreator();
                    string[] resources =
                    {
                        "Handwriting_Generator.Resources.testing.0.jpg",
                        "Handwriting_Generator.Resources.testing.1.jpg",
                        "Handwriting_Generator.Resources.testing.2.jpg"
                    };

                    for (int i = 0; i < resources.Length; i++)
                    {
                        string formPath = Path.Combine(formsDirectory, i.ToString(CultureInfo.InvariantCulture) + ".jpg");
                        using (Stream resource = Assembly.GetExecutingAssembly().GetManifestResourceStream(resources[i]))
                        {
                            if (resource == null)
                                throw new FileNotFoundException("Не найден встроенный образец бланка.");

                            using (FileStream formFile = File.Create(formPath))
                                resource.CopyTo(formFile);
                        }
                        creator.Add(formPath);
                    }

                    Font font = creator.GetFont();
                    new FontAligner(font).Align();
                    try
                    {
                        font.Save(cachePath);
                    }
                    catch (Exception)
                    {
                        // The in-memory font still works even if the local cache cannot be written.
                    }
                    return font;
                }
                finally
                {
                    try
                    {
                        if (Directory.Exists(formsDirectory))
                            Directory.Delete(formsDirectory, true);
                    }
                    catch (IOException)
                    {
                    }
                    catch (UnauthorizedAccessException)
                    {
                    }
                }
            }
            finally
            {
                Environment.CurrentDirectory = previousDirectory;
            }
        }

        private void SelectPreset(object sender, RoutedEventArgs e)
        {
            Sheet sheet;
            switch (PresetsComboBox.SelectedIndex)
            {
                default://lined 
                    sheet = Sheet.LeftLinedSheet();
                    break;
                case 1: //checkered
                    sheet = Sheet.LeftCheckeredSheet();
                    break;
                case 2: //a4
                    sheet = Sheet.A4Sheet();
                    break;
            }

            WidthTextBox.Text = sheet.Width.ToString("G4", CultureInfo.InvariantCulture);
            HeightTextBox.Text = sheet.Height.ToString("G4", CultureInfo.InvariantCulture);
            LeftMarginTextBox.Text = sheet.LeftMargin.ToString("G4", CultureInfo.InvariantCulture);
            RightMarginTextBox.Text = sheet.RightMargin.ToString("G4", CultureInfo.InvariantCulture);
            LineHeightTextBox.Text = sheet.FirstLineHeight.ToString("G4", CultureInfo.InvariantCulture);
            LineDistanceTextBox.Text = sheet.DistBetweenLines.ToString("G4", CultureInfo.InvariantCulture);
            LineCountTextBox.Text = sheet.LineCount.ToString("G4", CultureInfo.InvariantCulture);
        }

        private void FilterNumbers(object sender, TextCompositionEventArgs e)
        {
            foreach (char c in e.Text)
            {
                if (!Char.IsDigit(c) && c != '.')
                {
                    e.Handled = true;
                    break;
                }
            }
        }

        private List<Sheet> CreateSheetSequence()
        {
            Sheet defined = new Sheet();
            try
            {
                defined.Width = double.Parse(WidthTextBox.Text, CultureInfo.InvariantCulture);
                defined.Height = double.Parse(HeightTextBox.Text, CultureInfo.InvariantCulture);
                defined.LeftMargin = double.Parse(LeftMarginTextBox.Text, CultureInfo.InvariantCulture);
                defined.RightMargin = double.Parse(RightMarginTextBox.Text, CultureInfo.InvariantCulture);
                defined.FirstLineHeight = double.Parse(LineHeightTextBox.Text, CultureInfo.InvariantCulture);
                defined.DistBetweenLines = double.Parse(LineDistanceTextBox.Text, CultureInfo.InvariantCulture);
                defined.LineCount = int.Parse(LineCountTextBox.Text, CultureInfo.InvariantCulture);
            }
            catch (FormatException)
            {
                return null;
            }

            Sheet inverted = new Sheet();
            inverted.Width = defined.Width;
            inverted.Height = defined.Height;
            inverted.LeftMargin = defined.RightMargin;
            inverted.RightMargin = defined.LeftMargin;
            inverted.FirstLineHeight = defined.FirstLineHeight;
            inverted.DistBetweenLines = defined.DistBetweenLines;
            inverted.LineCount = defined.LineCount;

            List<Sheet> sheetTemplates = new List<Sheet>();
            if (InvertCheckBox.IsChecked == true)
            {
                sheetTemplates.Add(inverted.Copy());
                sheetTemplates.Add(defined.Copy());
            }
            else
            {
                sheetTemplates.Add(defined.Copy());
                sheetTemplates.Add(inverted.Copy());
            }

            return sheetTemplates;
        }

        private void UpdatePreview()
        {
            if (renderer == null)
            {
                PreviousPageButton.IsEnabled = false;
                NextPageButton.IsEnabled = false;
                PageNumberText.Text = "— / —";
                return;
            }

            int pageCount = renderer.GetPageCount();
            if (pageCount == 0)
            {
                PreviousPageButton.IsEnabled = false;
                NextPageButton.IsEnabled = false;
                PageNumberText.Text = "— / —";
                PreviewImage.Source = null;
                return;
            }

            PreviousPageButton.IsEnabled = curPreviewPage != 0;
            NextPageButton.IsEnabled = curPreviewPage != pageCount - 1;
            PageNumberText.Text = (curPreviewPage + 1).ToString(CultureInfo.CurrentCulture)
                + " / " + pageCount.ToString(CultureInfo.CurrentCulture);

            PreviewImage.Source = BitmapUtils.ImageSourceForBitmap(renderer.GetPage(curPreviewPage));
        }

        private void Render(object sender, RoutedEventArgs e)
        {
            string text = TextToRender.Text;
            if (string.IsNullOrWhiteSpace(text))
            {
                MessageBox.Show(this, "Сначала введите текст для создания рукописных страниц.", "Нет текста", MessageBoxButton.OK, MessageBoxImage.Information);
                TextToRender.Focus();
                return;
            }

            if (selectedFont == null)
            {
                MessageBox.Show(this,
                    "Встроенный образец не загрузился. Нажмите Ctrl+Shift+F, чтобы выбрать файл .hfs, или Ctrl+Shift+E, чтобы открыть редактор шрифтов.",
                    "Шрифт не выбран", MessageBoxButton.OK, MessageBoxImage.Information);
                return;
            }
            List<Sheet> sheets = CreateSheetSequence();
            if (sheets == null)
            {
                MessageBox.Show(this, "Проверьте настройки страницы.", "Ошибка", MessageBoxButton.OK, MessageBoxImage.Warning);
                return;
            }

            TextConverter textConverter = new TextConverter(text);
            renderer = new TextRenderer(textConverter.Convert(), sheets, selectedFont, true);
            curPreviewPage = 0;
            UpdatePreview();
        }

        private void SelectFont(object sender, RoutedEventArgs e)
        {
            OpenFileDialog dialog = new OpenFileDialog();
            dialog.Filter = "Файл шрифта (*.hfs)|*.hfs";
            dialog.Title = "Выберите файл шрифта";
            if (dialog.ShowDialog() != true)
                return;

            string path = dialog.FileName;

            try
            {
                selectedFont = new Font(path);
            }
            catch (FontLoadingException)
            {
                selectedFont = null;
                MessageBox.Show(this, "Не удалось загрузить шрифт. Проверьте, что выбран файл формата .hfs.", "Ошибка", MessageBoxButton.OK, MessageBoxImage.Error);
                return;
            }
        }

        private void ChangePreview(object sender, RoutedEventArgs e)
        {
            if (sender == PreviousPageButton)
                curPreviewPage--;
            else if (sender == NextPageButton)
                curPreviewPage++;

            Debug.Assert(renderer == null ? curPreviewPage == 0 : curPreviewPage >= 0 && curPreviewPage < renderer.GetPageCount());

            UpdatePreview();
        }

        private void Export(object sender, RoutedEventArgs e)
        {
            if (renderer == null)
            {
                MessageBox.Show(this, "Сначала создайте предварительный просмотр.", "Нет страниц для сохранения", MessageBoxButton.OK, MessageBoxImage.Information);
                return;
            }

            System.Windows.Forms.FolderBrowserDialog dialog = new System.Windows.Forms.FolderBrowserDialog();
            System.Windows.Forms.DialogResult result = dialog.ShowDialog();
            if (result != System.Windows.Forms.DialogResult.OK)
                return;

            int i = 0;
            while (true)
            {
                System.Drawing.Bitmap page = renderer.GetPage(i);
                if (page == null)
                    break;
                page.SetResolution((float)(Font.pixelsPerCmH * 2.54), (float)(Font.pixelsPerCmV * 2.54));
                page.Save(dialog.SelectedPath + "/" + i + ".png");
                i++;
            }
        }

        private void OpenFontEditor(object sender, RoutedEventArgs e)
        {
            FontEditor editor = new FontEditor();
            editor.Owner = this;
            editor.ShowDialog();
        }

        private void PreviousPage(object sender, RoutedEventArgs e)
        {
            if (renderer != null && PreviousPageButton.IsEnabled)
                ChangePreview(PreviousPageButton, e);
        }

        private void NextPage(object sender, RoutedEventArgs e)
        {
            if (renderer != null && NextPageButton.IsEnabled)
                ChangePreview(NextPageButton, e);
        }

        private void ShowPageSettings(object sender, RoutedEventArgs e)
        {
            PageSettingsOverlay.Visibility = Visibility.Visible;
        }

        private void ClosePageSettings(object sender, MouseButtonEventArgs e)
        {
            PageSettingsOverlay.Visibility = Visibility.Collapsed;
        }

        private void KeepPageSettingsOpen(object sender, MouseButtonEventArgs e)
        {
            e.Handled = true;
        }

        private const double MinPreviewZoom = 0.5;
        private const double MaxPreviewZoom = 3.0;
        private double previewZoom = 1.0;

        private void SetPreviewZoom(double zoom)
        {
            previewZoom = Math.Max(MinPreviewZoom, Math.Min(MaxPreviewZoom, zoom));
            PreviewScaleTransform.ScaleX = previewZoom;
            PreviewScaleTransform.ScaleY = previewZoom;
        }

        private void StartPreviewPan(object sender, MouseButtonEventArgs e)
        {
            if (e.LeftButton != MouseButtonState.Pressed || !PreviewPage.IsMouseOver)
                return;

            PreviewScrollViewer.UpdateLayout();
            if (PreviewScrollViewer.ExtentWidth <= PreviewScrollViewer.ViewportWidth
                && PreviewScrollViewer.ExtentHeight <= PreviewScrollViewer.ViewportHeight)
                return;

            previewPanStartPoint = e.GetPosition(PreviewScrollViewer);
            previewPanStartHorizontalOffset = PreviewScrollViewer.HorizontalOffset;
            previewPanStartVerticalOffset = PreviewScrollViewer.VerticalOffset;
            previewCursorBeforePan = PreviewScrollViewer.Cursor;
            if (!PreviewScrollViewer.CaptureMouse())
                return;

            isPreviewPanning = true;
            PreviewScrollViewer.Cursor = Cursors.Hand;
            e.Handled = true;
        }

        private void UpdatePreviewPan(object sender, MouseEventArgs e)
        {
            if (!isPreviewPanning)
                return;

            if (e.LeftButton != MouseButtonState.Pressed)
            {
                StopPreviewPan();
                return;
            }

            Point currentPoint = e.GetPosition(PreviewScrollViewer);
            double deltaX = currentPoint.X - previewPanStartPoint.X;
            double deltaY = currentPoint.Y - previewPanStartPoint.Y;
            PreviewScrollViewer.ScrollToHorizontalOffset(previewPanStartHorizontalOffset - deltaX);
            PreviewScrollViewer.ScrollToVerticalOffset(previewPanStartVerticalOffset - deltaY);
            e.Handled = true;
        }

        private void EndPreviewPan(object sender, MouseButtonEventArgs e)
        {
            if (!isPreviewPanning)
                return;

            StopPreviewPan();
            e.Handled = true;
        }

        private void PreviewLostMouseCapture(object sender, MouseEventArgs e)
        {
            StopPreviewPan();
        }

        private void StopPreviewPan()
        {
            if (!isPreviewPanning)
                return;

            isPreviewPanning = false;
            PreviewScrollViewer.Cursor = previewCursorBeforePan;
            if (PreviewScrollViewer.IsMouseCaptured)
                PreviewScrollViewer.ReleaseMouseCapture();
        }

        private void PreviewMouseWheel(object sender, MouseWheelEventArgs e)
        {
            if (e.Delta == 0)
                return;

            double wheelSteps = e.Delta / 120.0;
            double scrollDistance = Math.Abs(wheelSteps) * 60.0;
            if ((Keyboard.Modifiers & ModifierKeys.Shift) != 0)
            {
                PreviewScrollViewer.ScrollToVerticalOffset(
                    PreviewScrollViewer.VerticalOffset - Math.Sign(e.Delta) * scrollDistance);
            }
            else if ((Keyboard.Modifiers & ModifierKeys.Alt) != 0)
            {
                PreviewScrollViewer.ScrollToHorizontalOffset(
                    PreviewScrollViewer.HorizontalOffset - Math.Sign(e.Delta) * scrollDistance);
            }
            else
            {
                SetPreviewZoom(previewZoom + wheelSteps * 0.1);
            }

            e.Handled = true;
        }

        private void SuppressContextMenu(object sender, ContextMenuEventArgs e)
        {
            e.Handled = true;
        }

        private void WindowPreviewKeyDown(object sender, KeyEventArgs e)
        {
            if (e.Key == Key.Escape && PageSettingsOverlay.Visibility == Visibility.Visible)
            {
                PageSettingsOverlay.Visibility = Visibility.Collapsed;
                e.Handled = true;
                return;
            }

            if (Keyboard.Modifiers == (ModifierKeys.Control | ModifierKeys.Shift))
            {
                switch (e.Key)
                {
                    case Key.F:
                        SelectFont(this, e);
                        break;
                    case Key.E:
                        OpenFontEditor(this, e);
                        break;
                    case Key.P:
                        ShowPageSettings(this, e);
                        break;
                    case Key.S:
                        Export(this, e);
                        break;
                    default:
                        return;
                }

                e.Handled = true;
                return;
            }

            if ((Keyboard.Modifiers & ModifierKeys.Control) != 0
                && (e.Key == Key.D0 || e.Key == Key.NumPad0))
            {
                SetPreviewZoom(1.0);
                e.Handled = true;
            }
        }
    }
}
