class Solution {
    public int maxArea(int[] height) {
        int maxAreas = 0;
        // int ans = max;
        int n = height.length;

        int i = 0;
        int j = n - 1;

        while(i <= j){
            int currLength = j - i;
            int currMin = Math.min(height[i],height[j]);
            int currAreas = currLength * currMin;
            maxAreas = Math.max(maxAreas, currAreas);

            if(height[i] <= height[j]){
                i++;
            }else{
                j--;
            }
        }

        return maxAreas;
    }
}