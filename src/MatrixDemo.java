public class MatrixDemo {
    public static void main(String[] args) {
        // Создаем матрицы
        double[][] data1 = {{1, 2, 3}, {4, 5, 6}};
        double[][] data2 = {{7, 8}, {9, 10}, {11, 12}};
        double[][] data3 = {{1, 1}, {1, 1}};

        Matrix matrix1 = new Matrix(data1);
        Matrix matrix2 = new Matrix(data2);
        Matrix matrix3 = new Matrix(data3);

        System.out.println("Матрица 1 (2x3):");
        matrix1.print();

        System.out.println("\nМатрица 2 (3x2):");
        matrix2.print();

        System.out.println("\nМатрица 3 (2x2):");
        matrix3.print();

        // Умножение матриц
        System.out.println("\nУмножение матриц 1 и 2:");
        Matrix multiplicationResult = matrix1.multiply(matrix2);
        multiplicationResult.print();

        // Умножение на число
        System.out.println("\nМатрица 1 умноженная на 2:");
        Matrix scalarResult = matrix1.multiply(2);
        scalarResult.print();

        // Сложение матриц
        System.out.println("\nСложение матрицы 3 с самой собой:");
        Matrix additionResult = matrix3.add(matrix3);
        additionResult.print();
    }
}