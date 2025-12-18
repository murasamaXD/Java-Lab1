//Мої варіанти завдань 1 лабораторної - 0, 5, 5

public class MatrixProcessor {
    public static void main(String[] args) {
        try {
            char a = 2;
            char[][] B = {
                    {'A', 'B', 'C'},
                    {'D', 'E', 'F'},
                    {'G', 'H', 'I'}
            };

            if (B.length == 0 || B[0].length == 0) {
                throw new Exception("Матриця B не може бути порожньою.");
            }

            int rows = B.length;
            int cols = B[0].length;
            char[][] C = new char[rows][cols];

            System.out.println("Результат першої дії (Матриця C = a * B):");
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    C[i][j] = (char) (a * B[i][j]);
                    System.out.print((int) C[i][j] + " ");
                }
                System.out.println();
            }

            long totalSum = 0;
            for (int i = 0; i < rows; i++) {
                if (i % 2 == 0) {
                    char min = C[i][0];
                    for (int j = 1; j < cols; j++) {
                        if (C[i][j] < min) min = C[i][j];
                    }
                    totalSum += min;
                    System.out.println("Рядок " + i + " (парний): min = " + (int)min);
                } else {
                    char max = C[i][0];
                    for (int j = 1; j < cols; j++) {
                        if (C[i][j] > max) max = C[i][j];
                    }
                    totalSum += max;
                    System.out.println("Рядок " + i + " (непарний): max = " + (int)max);
                }
            }

            System.out.println("\nПідсумкова сума: " + totalSum);

        } catch (NullPointerException e) {
            System.err.println("Помилка: Матриця не ініціалізована (null).");
        } catch (Exception e) {
            System.err.println("Виникла помилка: " + e.getMessage());
        }
    }
}