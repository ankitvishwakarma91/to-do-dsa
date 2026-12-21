class Solution {
    public int calculateScore(String word, String chars, int[] limits) {

        int score = 0;

        int[] freq = new int[26];
        for (int i = 0; i < chars.length(); i++) {
            freq[chars.charAt(i) - 'a'] = limits[i];
        }

        int[] fre = new int[26];
        for (int i = 0; i < word.length(); i++) {

            fre[word.charAt(i) - 'a']++;
        }

        for (int i = 0; i < 26; i++) {
            if (fre[i] != 0) {
                score += Math.min(fre[i], freq[i]);
            }
        }
        return score;
    }
}