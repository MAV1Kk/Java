
import java.util.ArrayList;
import java.util.List;
/**
 * ІО-36 Гарбузюк М.В. 
 */

interface SentenceElement {
    String toString();
}

class Letter {
    private final char value;

    public Letter(char value) {
        this.value = value;
    }

    public char getValue() {
        return value;
    }

    public boolean equalsIgnoreCase(char other) {
        return Character.toLowerCase(this.value) == Character.toLowerCase(other);
    }

    @Override
    public String toString() {
        return String.valueOf(value);
    }
}

class Punctuation implements SentenceElement {
    private final char symbol;

    public Punctuation(char symbol) {
        this.symbol = symbol;
    }

    @Override
    public String toString() {
        return String.valueOf(symbol);
    }
}

class Word implements SentenceElement {
    private final List<Letter> letters;

    public Word(String rawWord) {
        letters = new ArrayList<>();
        for (char c : rawWord.toCharArray()) {
            letters.add(new Letter(c));
        }
    }

    public void removePreviousOccurrencesOfLastLetter() {
        if (letters.size() <= 1) return;

        Letter lastLetter = letters.get(letters.size() - 1);
        
        for (int i = letters.size() - 2; i >= 0; i--) {
            if (letters.get(i).equalsIgnoreCase(lastLetter.getValue())) {
                letters.remove(i);
            }
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Letter l : letters) {
            sb.append(l);
        }
        return sb.toString();
    }
}

/**
 * Клас, що представляє речення.
 */
class Sentence {
    private final List<SentenceElement> elements;

    public Sentence(List<SentenceElement> elements) {
        this.elements = elements;
    }

    public List<SentenceElement> getElements() {
        return elements;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (SentenceElement el : elements) {
            // Додаємо пробіл перед словом, якщо це не початок речення
             if (el instanceof Word && sb.length() > 0) {
                 sb.append(" ");
             }
            sb.append(el.toString());
        }
        return sb.toString();
    }
}

// Клас, що представляє текст.
class Text {
    private final List<Sentence> sentences;

    public Text(String rawText) {
        this.sentences = parseText(rawText);
    }

    // Метод виконує завдання варіанту для всього тексту.
    public void process() {
        for (Sentence sentence : sentences) {
            for (SentenceElement element : sentence.getElements()) {
                if (element instanceof Word) {
                    ((Word) element).removePreviousOccurrencesOfLastLetter();
                }
            }
        }
    }

    // Парсинг рядка у структуру класів.
    private List<Sentence> parseText(String raw) {
        // Очистка від зайвих пробілів
        String cleanedText = raw.replaceAll("[\\s\\t]+", " ").trim();
        
        List<Sentence> result = new ArrayList<>();
        
        // Розбиття на речення
        String[] rawSentences = cleanedText.split("(?<=[.!?]) ");
        
        for (String sVal : rawSentences) {
            result.add(parseSentence(sVal));
        }
        
        return result;
    }

    private Sentence parseSentence(String rawSentence) {
        List<SentenceElement> elements = new ArrayList<>();
        StringBuilder wordBuffer = new StringBuilder();

        for (int i = 0; i < rawSentence.length(); i++) {
            char c = rawSentence.charAt(i);
            
            if (Character.isLetterOrDigit(c)) {
                wordBuffer.append(c);
            } else {
                // Якщо накопичилось слово, зберігаємо його
                if (wordBuffer.length() > 0) {
                    elements.add(new Word(wordBuffer.toString()));
                    wordBuffer.setLength(0);
                }
                // Якщо це не пробіл, додаємо як знак
                if (!Character.isWhitespace(c)) {
                    elements.add(new Punctuation(c));
                }
            }
        }
        // Додаємо останнє слово
        if (wordBuffer.length() > 0) {
            elements.add(new Word(wordBuffer.toString()));
        }
        
        return new Sentence(elements);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Sentence s : sentences) {
            sb.append(s.toString()).append(" ");
        }
        return sb.toString().trim();
    }
}

public class lab4 {
    public static void main(String[] args) {
        System.out.println("--- Lab 4 Started ---");
        
        // Вхідний текст з табуляціями та зайвими пробілами
        String input = "ІО-         36           Гарбузюк М    \n             .          В. ";
        
        System.out.println("Raw Input: [" + input + "]");
        
        try {
            // Створення об'єкту Текст
            Text textObj = new Text(input);
            System.out.println("Parsed Text: " + textObj);
            
            textObj.process();
            
            System.out.println("Processed Text: " + textObj);
            
        } catch (Exception e) {
            System.err.println("Critical error: " + e.getMessage());
            e.printStackTrace();
        }
        
        System.out.println("--- Lab 4 Finished ---");
    }
}