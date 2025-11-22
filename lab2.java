
/**
 * ІО-36 Гарбузюк М.В. 
 * Варіант:
 * C3 = 3603 % 3 = 0
 * C17 = 3603 % 17 = 16
 */
public class lab2 {

    public static void main(String[] args) {
        try {
            // Використовуємо StringBuilder безпосередньо
            StringBuilder text = new StringBuilder("ІО-         36           Гарбузюк М                 .          В. ");

            System.out.println("Original text:");
            System.out.println(text.toString());

            processText(text);

            System.out.println("Result text:");
            System.out.println(text.toString());

        } catch (Exception e) {
            System.err.println("Error during execution: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Метод обробляє текст, змінюючи StringBuilder на місці.
     */
    private static void processText(StringBuilder sb) {
        int n = sb.length();
        int wordStart = -1;

        for (int i = 0; i < n; i++) {
            char currentChar = sb.charAt(i);

            // Перевірка, чи є символ роздільником
            if (isSeparator(currentChar)) {
                if (wordStart != -1) {
                    // Кінець слова знайдено. Обробляємо слово від wordStart до i
                    int newEndIndex = processWord(sb, wordStart, i);
                    
                    // Коригуємо індекс i, оскільки довжина тексту могла зменшитися
                    int lengthDiff = i - newEndIndex;
                    i -= lengthDiff;
                    n -= lengthDiff;
                    
                    wordStart = -1; // Скидаємо прапорець початку слова
                }
            } else {
                // Якщо це не роздільник і початок слова ще не встановлено
                if (wordStart == -1) {
                    wordStart = i;
                }
            }
        }

        // Обробка останнього слова, якщо текст не закінчується роздільником
        if (wordStart != -1) {
            processWord(sb, wordStart, n);
        }
    }

    /**
     * Обробляє окреме слово всередині StringBuilder.
     */
    private static int processWord(StringBuilder sb, int start, int end) {
        if (end - start <= 1) {
            return end; // Слово з 1 літери не змінюється
        }

        // Отримуємо останню літеру слова
        char lastChar = sb.charAt(end - 1);
        // Приводимо до нижнього регістру для порівняння
        char lastCharLow = Character.toLowerCase(lastChar);

        int current = start;
        // Проходимо до передостаннього символу
        while (current < end - 1) {
            char c = sb.charAt(current);
            
            // Порівнюємо символи
            if (Character.toLowerCase(c) == lastCharLow) {
                sb.deleteCharAt(current);
                end--; // Довжина слова зменшилась
                // Індекс current не збільшуємо, бо наступний символ зсунувся на це місце
            } else {
                current++;
            }
        }
        return end;
    }

    private static boolean isSeparator(char c) {
        // Список основних роздільників
        return c == ' ' || c == ',' || c == '.' || c == '!' || c == '?' 
            || c == ';' || c == ':' || c == '\n' || c == '\t';
    }
}