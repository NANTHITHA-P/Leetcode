class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> mp = new HashMap<>();
        for(int i=0;i<arr.length;i++){
            String s = arr[i];
            mp.put(s,mp.getOrDefault(s,0)+1);
        }
        int n = 1;
        String res = "";
        for(int i=0;i<arr.length;i++){
            if(mp.get(arr[i]) == 1){
                if(n==k){
                res = arr[i];
                break;
                }
                n++;
            }
        }
        return res;
    }
}