package DSA;


import java.util.HashMap;

class Solution {
    public static boolean isAnagram(String s, String t) {

        // Step 1: Check lengths
        if(s.length() != t.length()) {
            return false;
        }

        // Step 2: Create HashMap
        HashMap<Character, Integer> map = new HashMap<>();

        // Step 3: Count characters in s
        for(int i = 0; i < s.length(); i++) {

            Character ch = s.charAt(i);

            if(map.containsKey(ch)) {
                Integer count = map.get(ch);
                count++;
                map.put(ch, count);
            }
            else {
                map.put(ch, 1);
            }
        }

        // Step 4: Decrease frequencies using t
        for(int i = 0; i < t.length(); i++) {

            Character ch = t.charAt(i);

            if(!map.containsKey(ch)) {
                return false;
            }

            Integer count = map.get(ch);

            if(count == 0) {
                return false;
            }

            count--;
            map.put(ch, count);
        }

        return true;
    }


    public static void main(String[] args) 
    {
        String str1 = "abbsbabab";
        String str2 = "bahsghdhd";

        System.out.println(isAnagram(str1, str2));
        
    }
}

