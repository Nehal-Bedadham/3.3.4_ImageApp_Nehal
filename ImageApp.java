import java.io.File;

/** Demonstrates each required image transformation and saves the results. */
public class ImageApp {
    public static void main(String[] args) {
        Picture original = new Picture("lib/forest-path.jpg");
        new File("solo-output").mkdirs();
        save(original, "00_original");
        save(ImageEditor.changeColor(original), "01_recolor");
        save(ImageEditor.negative(original), "02_negative");
        save(ImageEditor.grayscale(original), "03_grayscale");
        save(ImageEditor.rotate(original, 180), "04_180");
        save(ImageEditor.rotate(original, 90), "05_clockwise");
        save(ImageEditor.rotate(original, -90), "06_counterclockwise");

        Picture combined = new Picture(original);
        ImageEditor.paste(combined, new Picture("lib2/robot-g13e1b1d67_1280.png"),
                          210, 80, false);
        ImageEditor.paste(combined, new Picture("lib2/butterfly-g61ce9fba8_1280.png"),
                          70, 370, true);
        save(combined, "07_combined");
        System.out.println("Finished. Open the solo-output folder.");
    }

    private static void save(Picture picture, String name) {
        picture.write("solo-output/" + name + ".png");
        if (Boolean.getBoolean("show")) picture.explore();
    }
}
