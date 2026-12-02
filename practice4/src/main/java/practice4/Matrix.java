package practice4;

// Практическая работа 4, задание 1
public class Matrix {
    private double[][] data;

    public Matrix(int rows, int cols) {
        if (rows <= 0 || cols <= 0) {
            throw new IllegalArgumentException("Размеры матрицы должны быть положительными");
        }
        this.data = new double[rows][cols];
    }

    // запись значения по индексам
    public void set(int row, int col, double value) {
        if (row < 0 || row >= data.length || col < 0 || col >= data[0].length) {
            throw new IllegalArgumentException("Недопустимый индекс");
        }
        data[row][col] = value;
    }

    public int getElementCount() {
        return data.length * data[0].length;
    }

    public double sum() {
        double total = 0;
        for (int i = 0; i < data.length; i++) {
            for (int j = 0; j < data[i].length; j++) {
                total += data[i][j];
            }
        }
        return total;
    }

    public void multiply(double factor) {
        for (int i = 0; i < data.length; i++) {
            for (int j = 0; j < data[i].length; j++) {
                data[i][j] *= factor;
            }
        }
    }

    public void add(double value) {
        for (int i = 0; i < data.length; i++) {
            for (int j = 0; j < data[i].length; j++) {
                data[i][j] += value;
            }
        }
    }

    public void print() {
        for (double[] row : data) {
            for (double v : row) {
                System.out.print(v + " ");
            }
            System.out.println();
        }
    }
}
