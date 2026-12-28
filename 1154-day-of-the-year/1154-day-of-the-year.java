class Solution {
    public int dayOfYear(String date) {
        int[] months = {31,28,31,30,31,30,31,31,30,31,30,31};
        int d = Integer.parseInt(date.substring(8,10));
        int m = Integer.parseInt(date.substring(5,7));
        int y = Integer.parseInt(date.substring(0,4));
        if(m == 1) return d;
        else{
        int sum = 0;
        for(int i=0;i<m-1;i++){
            sum+=months[i];
           // System.out.println(sum);
        }
        if((y%4==0 && y%100!=0 ) || ( y%400==0)){
           if(m>2){
            sum++;
           }
           return sum + d;
        }
        else{
        return sum+d;
        }
        }
    }
}