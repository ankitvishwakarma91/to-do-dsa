class Solution {

    public char shift(char ch, int x) {
        int val = x - '0';
        return (char) (ch + val);
    }

    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();
        int n = s.length();
        for (int i = 0; i < n; i++) {
            if (i % 2 != 0) {
                sb.append(shift(s.charAt(i - 1), s.charAt(i)));
            } else {
                sb.append(s.charAt(i));
            }
        }

        return sb.toString();
    }
}