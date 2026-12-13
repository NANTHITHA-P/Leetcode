class Solution {
    public String replaceDigits(String s) {
        String res = "";
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(ch >='0' && ch<='9'){
                int num = Integer.parseInt(String.valueOf(ch));
                int c = (int)s.charAt(i-1) + num;
                res+=(char)c;
            }
            else{
                res+=ch;
            }
        }
        return res;
    }
}