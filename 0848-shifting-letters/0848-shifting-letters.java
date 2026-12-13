class Solution {
    public String shiftingLetters(String s, int[] shifts) {
        char[] ch = s.toCharArray();
        int shift = 0;
        for(int i=s.length()-1;i>=0;i--){
            shift += shifts[i]; 
            shift = shift%26;
            int num = ch[i] - 97;
            ch[i] = (char)(((shift + num)%26) +97);
        }
        return new String(ch);
    }
}