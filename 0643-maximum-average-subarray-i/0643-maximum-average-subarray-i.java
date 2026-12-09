class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int n=nums.length;
       int i=0;
       int sum=0;
       double avg;
       int j;
       for(j=0;j<k;j++){
        sum+=nums[j];
       }
       double max=(double)sum/k;
       while(j<n){
        sum=nums[j]+sum;
        sum=sum-nums[i];
        avg=(double)sum/k;
        max=Math.max(avg,max);
        i++;
        j++;
       }return max;}}