class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> ans = new ArrayList<>();
        HashSet<Integer> on = new HashSet<>();

        for(int i : bulbs){
            if(on.contains(i)){
                on.remove(i);
            }else{
                on.add(i);
            }
        }

        for(int i : on){
            ans.add(i);
        }

        Collections.sort(ans);

        return ans;
    }
}