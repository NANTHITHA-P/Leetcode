class Solution {
    public String resultingString(String s) {
        if(s.equals("")) return "";
        Stack<Character> st = new Stack<>();
        int n = s.length();
        st.push(s.charAt(0));
        for(int i=1;i<n;i++){
            char ch =' ' ;
           if(!st.isEmpty())
            ch = st.peek();
           if(!st.isEmpty() && (Math.abs(ch- s.charAt(i)) == 1 || (ch == 'a' && s.charAt(i) == 'z') || (ch == 'z' && s.charAt(i) == 'a'))){
             st.pop();
           }
           else{
           st.push(s.charAt(i));
           }
        }
      // System.out.println(st);
       StringBuilder res = new StringBuilder();
       if(st.isEmpty()) return String.valueOf(res);
       else{
        int num = st.size();
       for(int i=0;i<num;i++){
        res.append(st.pop());
        //System.out.println(res);
       }
       }
      // System.out.println(res);
       return String.valueOf(res.reverse());
    }
}