class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            freq[ch-'a']++;
        }
        Arrays.sort(freq);
        int distinct = 0;
        for(int i=0;i<26;i++){
            if(freq[i]>0){
                distinct++;
            }
        }
        int d = distinct - k;
        if(d<=0) return 0;
        else{
            int sum = 0;
            for(int i=0;i<d;i++){
                sum += freq[i+(26-distinct)];
            }
            return sum;
        }
    }
}