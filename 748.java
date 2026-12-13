
class Solution {
    public String shortestCompletingWord(String licensePlate, String[] words) {

        int[] required = new int[26];

        for (char ch : licensePlate.toCharArray()) {
            if (Character.isLetter(ch)) {
                required[Character.toLowerCase(ch) - 'a']++;
            }
        }

        String result = "";

        for (String word : words) {

            int[] count = new int[26];

            for (char ch : word.toCharArray()) {
                count[ch - 'a']++;
            }

            boolean valid = true;

            for (int i = 0; i < 26; i++) {
                if (count[i] < required[i]) {
                    valid = false;
                    break;
                }
            }

            if (valid && (result.isEmpty() || word.length() < result.length())) {
                result = word;
            }
        }

        return result;
    }
}
