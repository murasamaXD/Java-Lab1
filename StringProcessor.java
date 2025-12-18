//Мої варіанти завдань 2 лабораторної - 2, 5

import java.util.Arrays;
import java.util.Comparator;

public class StringProcessor {
    public static void main(String[] args) {
        try {
            StringBuffer inputText = new StringBuffer(
                    "Learning takes time. Every student knows that learning requires time and patience. " +
                            "Time is a limited resource for every student."
            );

            if (inputText.length() == 0) {
                throw new Exception("Текст порожній.");
            }

            String cleanText = inputText.toString().replaceAll("[^a-zA-Zа-яА-Я\\s]", "");

            String[] words = cleanText.split("\\s+");

            String[] uniqueWords = new String[words.length];
            int uniqueCount = 0;

            for (String word : words) {
                if (word.isEmpty()) continue;

                boolean exists = false;
                for (int i = 0; i < uniqueCount; i++) {
                    if (uniqueWords[i].equalsIgnoreCase(word)) {
                        exists = true;
                        break;
                    }
                }

                if (!exists) {
                    uniqueWords[uniqueCount++] = word;
                }
            }

            uniqueWords = Arrays.copyOf(uniqueWords, uniqueCount);

            Arrays.sort(uniqueWords, new Comparator<String>() {
                @Override
                public int compare(String s1, String s2) {
                    return Character.toLowerCase(s1.charAt(0)) - Character.toLowerCase(s2.charAt(0));
                }
            });

            System.out.println("Оригінальний текст: " + inputText);
            System.out.println("\nСлова без повторень в алфавітному порядку (за першою літерою):");
            for (String word : uniqueWords) {
                System.out.print(word + " ");
            }
            System.out.println();

        } catch (NullPointerException e) {
            System.err.println("Помилка: Текст не ініціалізований.");
        } catch (Exception e) {
            System.err.println("Виникла помилка: " + e.getMessage());
        }
    }

}
