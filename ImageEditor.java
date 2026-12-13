import java.awt.Color;

/** Image operations using the PLTW Picture and Pixel library. */
public class ImageEditor {
    /** Swap the red and blue channels of every pixel. */
    public static Picture changeColor(Picture original) {
        Picture result = new Picture(original);
        for (Pixel[] row : result.getPixels2D()) {
            for (Pixel pixel : row) {
                int red = pixel.getRed();
                pixel.setRed(pixel.getBlue());
                pixel.setBlue(red);
            }
        }
        return result;
    }

    /** Invert each color channel. */
    public static Picture negative(Picture original) {
        Picture result = new Picture(original);
        for (Pixel[] row : result.getPixels2D()) {
            for (Pixel pixel : row) {
                pixel.setRed(255 - pixel.getRed());
                pixel.setGreen(255 - pixel.getGreen());
                pixel.setBlue(255 - pixel.getBlue());
            }
        }
        return result;
    }

    /** Give all three color channels the same average value. */
    public static Picture grayscale(Picture original) {
        Picture result = new Picture(original);
        for (Pixel[] row : result.getPixels2D()) {
            for (Pixel pixel : row) {
                int gray = (pixel.getRed() + pixel.getGreen() + pixel.getBlue()) / 3;
                pixel.setColor(new Color(gray, gray, gray));
            }
        }
        return result;
    }

    /** Rotate each pixel's coordinates using a row-vector matrix product. */
    public static Picture rotate(Picture original, int degrees) {
        Matrix2by2 matrix = Matrix2by2.rotation(degrees);
        int h = original.getHeight();
        int w = original.getWidth();
        Picture result;
        int rowShift;
        int colShift;
        // The offsets bring negative transformed coordinates back into the image.
        if (degrees == 180) {
            result = new Picture(h, w);
            rowShift = h - 1;
            colShift = w - 1;
        } else if (degrees == 90) {
            result = new Picture(w, h);
            rowShift = 0;
            colShift = h - 1;
        } else {
            result = new Picture(w, h);
            rowShift = w - 1;
            colShift = 0;
        }
        Pixel[][] source = original.getPixels2D();
        Pixel[][] target = result.getPixels2D();
        for (int r = 0; r < h; r++) {
            for (int c = 0; c < w; c++) {
                Vector1by2 position = new Vector1by2(r, c);
                Vector1by2 moved = Matrix2by2.multiply(position, matrix);
                int nr = (int) moved.getRow() + rowShift;
                int nc = (int) moved.getCol() + colShift;
                target[nr][nc].setColor(source[r][c].getColor());
            }
        }
        return result;
    }

    /** Near-white and fully transparent pixels count as background. */
    public static boolean isBackground(Pixel p) {
        return p.getAlpha() == 0 || (p.getRed() >= 245 &&
                p.getGreen() >= 245 && p.getBlue() >= 245);
    }

    /** Paste a small picture; blend=true averages foreground and background RGB. */
    public static void paste(Picture large, Picture small, int top, int left,
                             boolean blend) {
        Pixel[][] dest = large.getPixels2D();
        Pixel[][] src = small.getPixels2D();
        for (int r = 0; r < src.length; r++) {
            for (int c = 0; c < src[r].length; c++) {
                int y = top + r;
                int x = left + c;
                if (y < 0 || y >= dest.length || x < 0 || x >= dest[0].length) {
                    continue;
                }
                Pixel foreground = src[r][c];
                if (isBackground(foreground)) continue;
                Pixel background = dest[y][x];
                if (blend) {
                    int red = (foreground.getRed() + background.getRed()) / 2;
                    int green = (foreground.getGreen() + background.getGreen()) / 2;
                    int blue = (foreground.getBlue() + background.getBlue()) / 2;
                    background.setColor(new Color(red, green, blue));
                } else {
                    background.setColor(foreground.getColor());
                }
            }
        }
    }
}
