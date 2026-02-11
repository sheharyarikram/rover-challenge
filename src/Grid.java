public class Grid {
    private int x;
    private int y;
    private int n;
    private int[][] matrix;

    // Default constructor
    public Grid() {
        this.x = 0;
        this.y = 0;
        this.n = 10;
        this.matrix = new int[n][n];
    }

    public Grid(int size) {
        this.x = 0;
        this.y = 0;
        this.n = size;
        this.matrix = new int[size][size];
    }

    // Parameterized constructor
    public Grid(int x, int y, int n) {
        this.x = x;
        this.y = y;
        this.n = n;
        this.matrix = new int[n][n];
    }

    // Getters
    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getN() {
        return n;
    }

    public int[][] getMatrix() {
        return matrix;
    }

    // Setters
    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    public void setN(int n) {
        this.n = n;
        this.matrix = new int[n][n];
    }

    public void setMatrix(int[][] matrix) {
        this.matrix = matrix;
    }

    @Override
    public String toString() {
        return "Grid{" +
                "x=" + x +
                ", y=" + y +
                ", n=" + n +
                ", matrixSize=" + matrix.length + "x" + (matrix.length > 0 ? matrix[0].length : 0) +
                '}';
    }

    public String getGridCurrentLocation() {
        return "x =" + x + ",   y=" + y;
    }
}
