class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length-1;
        for(int i=0;i<nums.length;i++){
            if(nums[i]<0){
                nums[i] = nums[i] *-1;
            }
        }
        Arrays.sort(nums);
        long n1 = nums[n],n2 = nums[n-1];
        return n1*n2*(long)Math.pow(10,5);
    }
}