using System;
using System.Drawing;
using System.Runtime.InteropServices;

namespace GrblPilot.Handwriting
{
    /// <summary>Перевод bitmap страницы «Рукописи» в источник для WPF-предпросмотра.</summary>
    static class BitmapUtils
    {
        [DllImport("gdi32.dll", EntryPoint = "DeleteObject")]
        [return: MarshalAs(UnmanagedType.Bool)]
        public static extern bool DeleteObject([In] IntPtr hObject);

        /// <summary>
        /// Страница на белом листе: bitmap «Рукописи» кладётся на белый фон того же размера.
        /// Масштаб не меняется (1 px = 1 px), прозрачных краёв нет.
        /// </summary>
        public static Bitmap OnPaper(Bitmap page)
        {
            var sheet = new Bitmap(page.Width, page.Height, System.Drawing.Imaging.PixelFormat.Format32bppArgb);
            using (var graphics = Graphics.FromImage(sheet))
            {
                graphics.Clear(Color.White);
                graphics.DrawImageUnscaled(page, 0, 0);
            }
            return sheet;
        }

        public static System.Windows.Media.ImageSource ImageSourceForBitmap(Bitmap bmp)
        {
            var handle = bmp.GetHbitmap();
            try
            {
                return System.Windows.Interop.Imaging.CreateBitmapSourceFromHBitmap(handle, IntPtr.Zero,
                    System.Windows.Int32Rect.Empty,
                    System.Windows.Media.Imaging.BitmapSizeOptions.FromEmptyOptions());
            }
            finally { DeleteObject(handle); }
        }
    }
}
