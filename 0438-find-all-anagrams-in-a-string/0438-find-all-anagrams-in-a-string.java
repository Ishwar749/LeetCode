class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        
        int[] charsInWindow = new int[26];
        int[] charsOfP = new int[26];
        List<Integer> result = new ArrayList<>();

        for (int i = 0; i < p.length(); i++)
            charsOfP[p.charAt(i) - 'a']++;

        for (int i = 0; i < s.length(); i++) {
            charsInWindow[s.charAt(i) - 'a']++;

            int windowStart = (i - p.length()) + 1;
            if (windowStart - 1 >= 0) {
                charsInWindow[s.charAt(windowStart - 1) - 'a']--;
            }

            if (windowStart >= 0) {
                if (areEqual(charsInWindow, charsOfP))
                    result.add(windowStart);
            }
        }

        return result;
    }

    private boolean areEqual(int[] a, int[] b) {
        if (a.length != b.length) return false;

        for (int i = 0; i < a.length; i++)
            if (a[i] != b[i]) return false;

        return true;
    }
}