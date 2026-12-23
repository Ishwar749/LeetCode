class Solution {
    public int lengthOfLongestSubstring(String s) {

        if (s.isEmpty()) return 0;

        Map<Character, Integer> freq = new HashMap<>();

        int start = 0;
        freq.put(s.charAt(0), 0);
        int maxLength = 1;
        
        for (int end = 1; end < s.length(); end++) {
            char cur = s.charAt(end);

            if (freq.containsKey(cur)) {
                int ind = freq.get(cur);

                for (int i = start; i <= ind; i++) {
                    char toRemove = s.charAt(i);
                    freq.remove(toRemove);
                }

                start = ind + 1;
            }

            freq.put(cur, end);
            maxLength = Math.max(maxLength, (end - start) + 1);
        }

        return maxLength;
    }
}