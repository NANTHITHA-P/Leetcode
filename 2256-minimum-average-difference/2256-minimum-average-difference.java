class Solution {
    public int minimumAverageDifference(int[] nums) {
        long min = Long.MAX_VALUE;
        int n = nums.length;
        int ans = 0;
        long total=0,leftsum = 0,rightsum = 0,la = 0,ra =0;
        for(int i=0;i<n;i++){
            total+=nums[i];
        }
        for(int i=0;i<n;i++){
            leftsum+=nums[i];
            rightsum = total - leftsum;
            la=leftsum/(i+1);
            if(n-i-1 == 0) {
                ra = 0;
            }
            else{
            ra = rightsum/(n-i-1);
            }
            long diff = Math.abs(la-ra);
            if(diff<min){
                min = diff;
                ans = i;
            }
        }
        return ans;
    }
}