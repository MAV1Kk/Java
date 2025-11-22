import java.util.Random;

/**
 * ІО-36 Гарбузюк М.В. 
 * Варіант:
 * C5 = 3603 % 5 = 3 
 * C7 = 3603 % 7 = 5 
 * C11 = 3603 % 11 = 6 
 */
public class lab1 {

    public static void main(String[] args) {
        final int ROWS = 3;
        final int COLS = 4;
        // Діапазон для генерації (обмежимо для зручності відображення)
        final int MAX_VAL = 100; 

        try {
            char[][] matrixA = new char[ROWS][COLS];
            char[][] matrixB = new char[ROWS][COLS];
            char[][] matrixC = new char[ROWS][COLS];

            Random random = new Random();

            // Ініціалізація матриць A та B випадковими значеннями
            for (int i = 0; i < ROWS; i++) {
                for (int j = 0; j < COLS; j++) {
                    matrixA[i][j] = (char) random.nextInt(MAX_VAL);
                    matrixB[i][j] = (char) random.nextInt(MAX_VAL);
                }
            }

            System.out.println("Matrix A initialized:");
            printMatrix(matrixA);

            System.out.println("Matrix B initialized:");
            printMatrix(matrixB);

            // Виконання дії 1: C = A XOR B
            for (int i = 0; i < ROWS; i++) {
                for (int j = 0; j < COLS; j++) {
                    // Побітове виключне АБО
                    matrixC[i][j] = (char) (matrixA[i][j] ^ matrixB[i][j]);
                }
            }

            System.out.println("Matrix C (Result of A XOR B):");
            printMatrix(matrixC);

            // Виконання дії 2: Обчислення суми за умовою C11=6
            long finalSum = 0; // long для уникнення переповнення

            for (int j = 0; j < COLS; j++) {
                char colExtremeVal = matrixC[0][j]; // Початкове значення

                if (j % 2 == 0) {
                    // Парний стовпець: шукаємо максимум
                    for (int i = 1; i < ROWS; i++) {
                        if (matrixC[i][j] > colExtremeVal) {
                            colExtremeVal = matrixC[i][j];
                        }
                    }
                    System.out.printf("Col %d (Even) Max: %d%n", j, (int) colExtremeVal);
                } else {
                    // Непарний стовпець: шукаємо мінімум
                    for (int i = 1; i < ROWS; i++) {
                        if (matrixC[i][j] < colExtremeVal) {
                            colExtremeVal = matrixC[i][j];
                        }
                    }
                    System.out.printf("Col %d (Odd) Min: %d%n", j, (int) colExtremeVal);
                }
                finalSum += colExtremeVal;
            }

            System.out.println("Final Sum: " + finalSum);

        } catch (NegativeArraySizeException e) {
            System.err.println("Error: Negative array size.");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.err.println("Error: Array index out of bounds.");
        } catch (NullPointerException e) {
            System.err.println("Error: Matrix is null.");
        } catch (Exception e) {
            // Загальна обробка непередбачених помилок
            System.err.println("Unexpected error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Допоміжний метод для виводу матриці (виводимо як int для наочності)
    private static void printMatrix(char[][] matrix) {
        for (char[] row : matrix) {
            for (char val : row) {
                // Приводимо до int, щоб бачити числове значення char
                System.out.printf("%4d", (int) val);
            }
            System.out.println();
        }
        System.out.println();
    }
}