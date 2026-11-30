import java.io.*;
import java.util.*;

public class WordAnalyzer {

    public static void main(String[] args) {

        String fileName = "sample_article.txt";

        Map<String, Integer> wordFrequency = new HashMap<>();

        int totalWords = 0;
        int sentenceCount = 0;

        try {
            BufferedReader reader = new BufferedReader(new FileReader(fileName));

            StringBuilder text = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                text.append(line).append(" ");
            }

            reader.close();

            String originalText = text.toString();

            // Count sentences
            String[] sentences = originalText.trim().split("[.!?]+");

            if (!originalText.trim().isEmpty()) {
                sentenceCount = sentences.length;
            }

            // Convert to lowercase and remove punctuation
            String cleanedText = originalText.toLowerCase()
                    .replaceAll("[^a-z0-9\\s]", " ");

            // Split into words
            String[] words = cleanedText.trim().split("\\W+");

            for (String word : words) {
                if (!word.isEmpty()) {
                    totalWords++;

                    wordFrequency.put(
                        word,
                        wordFrequency.getOrDefault(word, 0) + 1
                    );
                }
            }

            int uniqueWords = wordFrequency.size();

            double averageSentenceLength = 0;

            if (sentenceCount > 0) {
                averageSentenceLength =
                        (double) totalWords / sentenceCount;
            }

            // Sort words by frequency
            List<Map.Entry<String, Integer>> wordList =
                    new ArrayList<>(wordFrequency.entrySet());

            wordList.sort((a, b) -> {
                if (!b.getValue().equals(a.getValue())) {
                    return b.getValue() - a.getValue();
                }
                return a.getKey().compareTo(b.getKey());
            });

            System.out.println("======================================");
            System.out.println("        TEXT ANALYSIS REPORT");
            System.out.println("======================================");

            System.out.println("Total Words           : " + totalWords);
            System.out.println("Unique Words          : " + uniqueWords);
            System.out.printf("Average Sentence Length: %.2f words%n",
                    averageSentenceLength);

            System.out.println();
            System.out.println("Top 10 Most Frequent Words");
            System.out.println("--------------------------------------");
            System.out.printf("%-5s %-20s %-10s%n",
                    "Rank", "Word", "Frequency");
            System.out.println("--------------------------------------");

            int limit = Math.min(10, wordList.size());

            for (int i = 0; i < limit; i++) {
                Map.Entry<String, Integer> entry = wordList.get(i);

                System.out.printf("%-5d %-20s %-10d%n",
                        i + 1,
                        entry.getKey(),
                        entry.getValue());
            }

            System.out.println("--------------------------------------");

        } catch (FileNotFoundException e) {
            System.out.println("Error: sample_article.txt not found.");
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}