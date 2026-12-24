class Solution {
    public int numDecodings(String s) {
      int[] dp = new int[s.length() + 1];
      dp[0] = 1;

      for (int i = 1; i <= s.length(); i++) {
        char cur = s.charAt(i - 1);

        if (cur >= '1' && cur <= '9') dp[i] += dp[i - 1];
        
        if (i > 1) {
            String two = s.charAt(i - 2) + "" + s.charAt(i - 1);
            int val = Integer.parseInt(two);

            if (val >= 10 && val <= 26) {
                dp[i] += dp[i - 2];
            }
        }
      }

      return dp[s.length()];
    }
}