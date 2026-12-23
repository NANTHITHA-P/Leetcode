
import java.util.*;

class Solution {
    public String shortestCompletingWord(String licensePlate, String[] words) {

        licensePlate = licensePlate.toLowerCase();
        HashMap<Character,Integer> m1 = new HashMap<>();

        for(int i = 0; i < licensePlate.length(); i++) {
            char ch = licensePlate.charAt(i);

            if(Character.isLetter(ch)) {
                m1.put(ch, m1.getOrDefault(ch, 0) + 1);
            }
        }

        String res = "";

        for(int i = 0; i < words.length; i++) {
            HashMap<Character,Integer> m2 = new HashMap<>();

            for(int j = 0; j < words[i].length(); j++) {
                char ch = words[i].charAt(j);
                m2.put(ch, m2.getOrDefault(ch, 0) + 1);
            }

            boolean valid = true;

            for(char ch : m1.keySet()) {
                if(m2.getOrDefault(ch, 0) < m1.get(ch)) {
                    valid = false;
                    break;
                }
            }

            if(valid && (res.equals("") || words[i].length() < res.length())) {
                res = words[i];
            }
        }

        return res;
    }
}
