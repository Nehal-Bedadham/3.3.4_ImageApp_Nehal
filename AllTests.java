import java.awt.Color;

/** Black-box tests: compare known inputs to independently calculated outputs. */
public class AllTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean correct) {
        if (correct) { passed++; System.out.println("PASS: " + name); }
        else { failed++; System.out.println("FAIL: " + name); }
    }

    private static boolean same(Vector1by2 v, double r, double c) {
        return Math.abs(v.getRow() - r) < 0.000001 &&
               Math.abs(v.getCol() - c) < 0.000001;
    }

    private static Color color(Picture p, int r, int c) {
        return p.getPixel(c, r).getColor();
    }

    public static void main(String[] args) {
        Vector1by2 u = new Vector1by2(2, 3);
        Vector1by2 v = new Vector1by2(4, -1);
        check("vector constructor and getters", same(u, 2, 3));
        check("vector addition", same(Vector1by2.add(u, v), 6, 2));
        check("dot product: 8 - 3 = 5", Vector1by2.dot(u, v) == 5);
        check("dot product with zero", Vector1by2.dot(u, new Vector1by2(0, 0)) == 0);
        Matrix2by2 m = new Matrix2by2(1, 2, 3, 4);
        check("matrix constructor and get", m.get(0,0)==1 && m.get(0,1)==2 &&
                                              m.get(1,0)==3 && m.get(1,1)==4);
        check("matrix column", same(m.column(1), 2, 4));
        check("vector times matrix: (11,16)", same(Matrix2by2.multiply(u, m), 11, 16));
        check("identity matrix", same(Matrix2by2.multiply(u, new Matrix2by2(1,0,0,1)),2,3));
        check("180 matrix", same(Matrix2by2.multiply(u, Matrix2by2.rotation(180)),-2,-3));
        check("90 clockwise matrix", same(Matrix2by2.multiply(u, Matrix2by2.rotation(90)),3,-2));
        check("90 counterclockwise matrix", same(Matrix2by2.multiply(u, Matrix2by2.rotation(-90)),-3,2));
        boolean rejected = false;
        try { Matrix2by2.rotation(45); } catch (IllegalArgumentException e) { rejected = true; }
        check("unsupported rotation rejected", rejected);

        Picture one = new Picture(1, 1);
        one.getPixel(0,0).setColor(new Color(30,90,150));
        check("recolor", color(ImageEditor.changeColor(one),0,0).equals(new Color(150,90,30)));
        check("negative", color(ImageEditor.negative(one),0,0).equals(new Color(225,165,105)));
        check("grayscale", color(ImageEditor.grayscale(one),0,0).equals(new Color(90,90,90)));
        check("original unchanged", color(one,0,0).equals(new Color(30,90,150)));

        // Distinct colors in a non-square image reveal wrong rotation directions.
        Picture grid = new Picture(2,3);
        Color[] colors = {Color.RED, Color.GREEN, Color.BLUE,
                          Color.YELLOW, Color.CYAN, Color.MAGENTA};
        for (int r=0; r<2; r++) for (int c=0; c<3; c++)
            grid.getPixel(c,r).setColor(colors[r*3+c]);
        verifyGrid("180 image", ImageEditor.rotate(grid,180),2,3,
                   new Color[]{colors[5],colors[4],colors[3],colors[2],colors[1],colors[0]});
        verifyGrid("clockwise image", ImageEditor.rotate(grid,90),3,2,
                   new Color[]{colors[3],colors[0],colors[4],colors[1],colors[5],colors[2]});
        verifyGrid("counterclockwise image", ImageEditor.rotate(grid,-90),3,2,
                   new Color[]{colors[2],colors[5],colors[1],colors[4],colors[0],colors[3]});

        Picture small = new Picture(1,2);
        small.getPixel(0,0).setColor(Color.RED);
        small.getPixel(1,0).setColor(Color.WHITE);
        Picture large = new Picture(1,2);
        for (Pixel p : large.getPixels2D()[0]) p.setColor(Color.BLUE);
        check("white is background", ImageEditor.isBackground(small.getPixel(1,0)));
        check("red is not background", !ImageEditor.isBackground(small.getPixel(0,0)));
        Picture mixed = new Picture(large);
        ImageEditor.paste(large,small,0,0,false);
        check("paste replacement", color(large,0,0).equals(Color.RED));
        check("white background skipped", color(large,0,1).equals(Color.BLUE));
        ImageEditor.paste(mixed,small,0,0,true);
        check("50/50 blend", color(mixed,0,0).equals(new Color(127,0,127)));
        ImageEditor.paste(mixed,small,0,2,false);
        check("out-of-bounds paste clipped", color(mixed,0,1).equals(Color.BLUE));
        System.out.println("Passed: " + passed + "   Failed: " + failed);
        if (failed > 0) throw new AssertionError("Tests failed");
    }

    private static void verifyGrid(String name, Picture p, int h, int w, Color[] expected) {
        boolean ok = p.getHeight()==h && p.getWidth()==w;
        if (ok) for (int r=0; r<h; r++) for (int c=0; c<w; c++)
            ok = ok && color(p,r,c).equals(expected[r*w+c]);
        check(name, ok);
    }
}
