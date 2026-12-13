/** A vector with two coordinates, in row-column order. */
public class Vector1by2 {
    private final double row;
    private final double col;

    public Vector1by2(double row, double col) {
        this.row = row;
        this.col = col;
    }

    public double getRow() { return row; }
    public double getCol() { return col; }

    /** Adds two vectors coordinate by coordinate. */
    public static Vector1by2 add(Vector1by2 u, Vector1by2 v) {
        return new Vector1by2(u.row + v.row, u.col + v.col);
    }

    /** Multiplies corresponding coordinates, then adds the products. */
    public static double dot(Vector1by2 u, Vector1by2 v) {
        return u.row * v.row + u.col * v.col;
    }
}
