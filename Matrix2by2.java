/** A matrix with two rows and two columns. */
public class Matrix2by2 {
    private final double[][] entries;

    public Matrix2by2(double a, double b, double c, double d) {
        entries = new double[][] {{a, b}, {c, d}};
    }

    public double get(int row, int col) {
        return entries[row][col];
    }

    /** A column of the matrix, represented as a two-entry vector. */
    public Vector1by2 column(int col) {
        return new Vector1by2(get(0, col), get(1, col));
    }

    /** A row vector times a matrix: dot the vector with each column. */
    public static Vector1by2 multiply(Vector1by2 v, Matrix2by2 m) {
        double first = Vector1by2.dot(v, m.column(0));
        double second = Vector1by2.dot(v, m.column(1));
        return new Vector1by2(first, second);
    }

    /** Matrices for image coordinates, where rows increase downward. */
    public static Matrix2by2 rotation(int degrees) {
        if (degrees == 180) return new Matrix2by2(-1, 0, 0, -1);
        if (degrees == 90) return new Matrix2by2(0, -1, 1, 0);
        if (degrees == -90) return new Matrix2by2(0, 1, -1, 0);
        throw new IllegalArgumentException("Use 90, -90, or 180 degrees.");
    }
}
