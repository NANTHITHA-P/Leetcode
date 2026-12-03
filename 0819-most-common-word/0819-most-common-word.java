class Solution {
    public String mostCommonWord(String paragraph, String[] banned) {
        paragraph = paragraph.toLowerCase();
        String[] str = paragraph.split("[^a-z]+");
        Map<String,Integer> mp = new HashMap<>();
        String res = "";
        for(String s : str){
            mp.put(s,mp.getOrDefault(s,0)+1);
        }
        for(int i=0;i<banned.length;i++){
            mp.remove(banned[i]);
        }
        int max = 0;
        for(String s : mp.keySet()){
            if(mp.get(s)>max){
                max = mp.get(s);
                res = s;
            }
        }
        return res;
    }
}