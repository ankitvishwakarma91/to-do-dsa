class Solution {
    public long appealSum(String s) {
        int n = s.length();

        long sum = 0;
        int[] last = new int[26];
        // for (int i = 0; i < n; i++) {
        //     HashSet<Character> set = new HashSet<>();

        //     for (int j = i; j < n; j++) {
        //         set.add(s.charAt(j));
        //         sum += set.size();
        //     }

        // }

        Arrays.fill(last, -1);

        for (int i = 0; i < n; i++) {

            long left = i - last[s.charAt(i) - 'a'];
            long right = n - i;
            sum += left * right;
            last[s.charAt(i) - 'a'] = i;
        }

        return sum;

    }
}