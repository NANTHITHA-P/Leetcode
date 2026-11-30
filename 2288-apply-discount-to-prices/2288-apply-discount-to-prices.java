class Solution {
    public String discountPrices(String sentence, int discount) {
        String[] str = sentence.split(" ");
        String res = "";
        for(String s:str){
            if(s.startsWith("$") && s.substring(1).matches("\\d+")){
                double num = Double.parseDouble(s.substring(1,s.length()));
                num = num * (100 - discount)/100.0;
                res+="$";
                res+=String.format("%.2f",num)+" ";
            }
            else{
                res+=s+" ";
            }
        }
        return res.trim();
    }
}