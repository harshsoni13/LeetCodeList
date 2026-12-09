class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int n=arr.length;
        int i=0;
        int j;
        int count=0;
        int sum=0;
        int avg;
        for(j=0;j<k;j++){
            sum+=arr[j];
        }
        avg=sum/k;
        if(avg>=threshold){
            count++;
        }
        while(j<n){
            sum=sum+arr[j];
            sum=sum-arr[i];
            avg=sum/k;
            if(avg>=threshold){
                count++;
            }
            i++;
            j++;
        }
        return count;}}