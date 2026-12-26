class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer,Integer> mp = new HashMap<>();
        for(int i=0;i<bulbs.size();i++){
            if(mp.containsKey(bulbs.get(i)) && mp.get(bulbs.get(i))!=0){
                mp.put(bulbs.get(i),0);
            }
            else
                mp.put(bulbs.get(i),1);
        }
        System.out.println(mp);
        List<Integer> li = new ArrayList<>();
        for(int i=0;i<bulbs.size();i++){
            if(mp.get(bulbs.get(i))==1 && !li.contains(bulbs.get(i))){
                li.add(bulbs.get(i));
            }
        }
        Collections.sort(li);
        return li;
    }
}