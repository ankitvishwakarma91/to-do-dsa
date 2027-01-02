class Solution {
    public int secondHighest(String s) {

        int n = s.length();

        int prev = -1;
        int curr = -1;
        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            if (Character.isDigit(ch)) {
                int va = ch - '0';

                if (curr < va) {
                    prev = curr;
                    curr = va;
                } else if (prev < va && curr > va) {
                    prev = va;
                }
            }
        }

        // Collections.sort(list);
        // System.out.println(list);
        return prev;
    }
}