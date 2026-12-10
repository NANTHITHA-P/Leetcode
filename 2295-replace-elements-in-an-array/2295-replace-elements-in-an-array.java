class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> mp = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            mp.put(nums[i],i);
        }
        for(int[] n : operations){
            int index = mp.get(n[0]);
            nums[index] = n[1];
            mp.remove(n[0]);
            mp.put(n[1],index);
        }
        return nums;
    }
}