class Solution {
    public int numUniqueEmails(String[] emails) {
        HashSet<String> s = new HashSet<>();
        for(int i=0;i<emails.length;i++){
            String[] part = emails[i].split("@");
            String local = part[0];
            String domain = part[1];
            if(local.contains("+")){
                local = local.substring(0,local.indexOf("+"));
            }
            local = local.replace(".","");
            String res = local + "@" + domain;
            s.add(res);
        }
        return s.size();
    }
}