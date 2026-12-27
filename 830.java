
import java.util.*;

class Solution {
    public List<List<Integer>> largeGroupPositions(String s) {

        List<List<Integer>> result = new ArrayList<>();

        int n = s.length();
        int i = 0;

        while (i < n) {

            int start = i;

            while (i < n && s.charAt(i) == s.charAt(start)) {
                i++;
            }

            if (i - start >= 3) {
                result.add(Arrays.asList(start, i - 1));
            }
        }

        return result;
    }
}
