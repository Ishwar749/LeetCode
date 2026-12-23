class Solution {
    public int compress(char[] chars) {
        StringBuilder sb = new StringBuilder();

        char prevChar = chars[0];
        int count = 1;

        for (int i = 1; i < chars.length; i++) {
            if (chars[i] == prevChar) {
                count++;
            }
            else {
                sb.append(prevChar);
                if (count > 1) sb.append(count);

                prevChar = chars[i];
                count = 1;
            }
        }

        sb.append(prevChar);
        if (count > 1) sb.append(count);

        for (int i = 0; i < sb.length(); i++) {
            chars[i] = sb.charAt(i);
        }

        return sb.length();
    }
}