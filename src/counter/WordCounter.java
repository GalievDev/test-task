package counter;

import java.util.HashMap;
import java.util.Map;

public class WordCounter {
    public static String wordCounter(String str, int n) {
        String[] words = str.split(" ");
        Map<String, Integer> count = new HashMap<>();

        for (String word : words) {
            if (count.containsKey(word)) {
                count.replace(word, count.get(word) + 1);
            } else {
                count.put(word, 1);
            }
        }

        var result = new StringBuilder();
        count.keySet().forEach(key -> {
            if (count.get(key) == n) {
                result.append(key);
            }
        });

        return result.toString();
    }
}
