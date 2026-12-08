import java.util.*;

class Solution {
    public int findShortestSubArray(int[] nums) {
        Map<Integer, Integer> count = new HashMap<>();
        Map<Integer, Integer> first = new HashMap<>();

        int degree = 0;
        int minLength = nums.length;

        for (int i = 0; i < nums.length; i++) {
            int num = nums[i];

            first.putIfAbsent(num, i);

            count.put(num, count.getOrDefault(num, 0) + 1);

            degree = Math.max(degree, count.get(num));

            if (count.get(num) == degree) {
                minLength = Math.min(
                        minLength,
                        i - first.get(num) + 1);
            }
        }

        return minLength;
    }
}