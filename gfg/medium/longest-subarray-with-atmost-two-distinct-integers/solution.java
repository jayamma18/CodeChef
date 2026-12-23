import java.util.HashMap;
import java.util.Map;

class Solution {
    public int totalElements(int[] arr) {
        Map<Integer, Integer> freq = new HashMap<>();
        int left = 0;
        int maxLen = 0;

        for (int right = 0; right < arr.length; right++) {
            int curr = arr[right];
            freq.put(curr, freq.getOrDefault(curr, 0) + 1);

            while (freq.size() > 2) {
                int drop = arr[left];
                int count = freq.get(drop) - 1;
                if (count == 0) {
                    freq.remove(drop);
                } else {
                    freq.put(drop, count);
                }
                left++;
            }

            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }
}