
import java.util.*;

class Solution {
    public String mostCommonWord(String paragraph, String[] banned) {

        Set<String> bannedSet = new HashSet<>();

        for (String word : banned) {
            bannedSet.add(word.toLowerCase());
        }

        String[] words = paragraph.toLowerCase().split("[^a-z]+");

        Map<String, Integer> map = new HashMap<>();

        String answer = "";
        int maxCount = 0;

        for (String word : words) {

            if (word.isEmpty() || bannedSet.contains(word)) {
                continue;
            }

            int count = map.getOrDefault(word, 0) + 1;
            map.put(word, count);

            if (count > maxCount) {
                maxCount = count;
                answer = word;
            }
        }

        return answer;
    }
}
