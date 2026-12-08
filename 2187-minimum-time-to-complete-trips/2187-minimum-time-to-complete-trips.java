class Solution {
    public long minimumTime(int[] time, int totalTrips) {
        long left=0;
        long right=(long)time[0]*totalTrips;
        for(int t:time){
            right=Math.min(right,(long)t*totalTrips);
        }
        while(left<right){
            long mid=left+(right-left)/2;
            if(isPossible(time,mid,totalTrips)){
                right=mid;
            }
            else{
                left=mid+1;
            }
        }
        return left;
    }
    public boolean isPossible(int[] time,long mid,int totalTrips){
        long actualTrips=0;
        for(int t: time){
            actualTrips+=mid/t;
            if(actualTrips>=totalTrips){
                return true;
            }
        }
        return false;
    }
}