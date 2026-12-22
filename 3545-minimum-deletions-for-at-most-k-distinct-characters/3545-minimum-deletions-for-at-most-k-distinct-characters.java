class Solution {
    public int minDeletion(String s, int k) {
        
        HashMap<Character, Integer> map = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        int distinctCount = map.size();

        if (distinctCount <= k) {
            return 0;
        }

        List<Integer> freqs = new ArrayList<>(map.values());
        Collections.sort(freqs);

        int dete = 0;
        int remvoe = distinctCount - k;

        for (int i = 0; i < remvoe; i++) {
            dete += freqs.get(i);
        }
        return dete;
    }
}