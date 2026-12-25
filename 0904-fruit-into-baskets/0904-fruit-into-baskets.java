class Solution {
    public int totalFruit(int[] fruits) {
    int left = 0,right = 0,maxFruits = 0;
    Map<Integer,Integer> basket = new HashMap<>();
    for(right = 0;right<fruits.length;right++){
        basket.put(fruits[right],basket.getOrDefault(fruits[right],0)+1);
        while(basket.size()>2){
            int fruitsCount = basket.get(fruits[left]);
            if(fruitsCount == 1){
                basket.remove(fruits[left]);
            }
            else{
                basket.put(fruits[left],fruitsCount-1);
            }
            left++;
        }
        maxFruits = Math.max(maxFruits,right-left+1);
      }
    return maxFruits;
    }
}