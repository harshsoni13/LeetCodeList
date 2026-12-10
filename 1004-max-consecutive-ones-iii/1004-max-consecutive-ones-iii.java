class Solution {
    public int longestOnes(int[] nums, int k) {
        int n=nums.length;
        int max=0;
        int i=0;
        int j=0;
        int zero=0;
        while(i<n){
            if(nums[i]==0){
                zero++;
            }
            while(zero>k){
                if(nums[j]==0){
                    zero--;
                }
                j++;
            }
            if(zero<=k){
                max=Math.max(max,i-j+1);
            }
            i++;
        }
        return max;}}