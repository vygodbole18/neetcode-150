/*
 * Valid Anagram (Easy)
 * https://leetcode.com/problems/valid-anagram/
 *
 * Approach: two strings are anagrams if every character occurs the same number
 * of times in both, irrespective of position (e.g. "carrace" and "racecar").
 * Build a HashMap for each string with key = character, value = frequency, then
 * compare the maps with equals(), which ignores insertion order.
 *
 * Time:  O(n + m), where n and m are the string lengths
 * Space: O(1), since each map holds at most 26 lowercase letters
 */
import java.util.HashMap;
import java.util.Map;
class Solution {
    public boolean isAnagram(String s, String t) {
        Map<Character, Integer> map1 = new HashMap<>();
        for(int i = 0; i < s.length(); i++){
            //int count = 0;
            char c = s.charAt(i);
            if(map1.containsKey(c)){
                map1.put(c,map1.get(c) + 1);
            }
            else{
                map1.put(c,1);
            }
        }
        Map<Character,Integer> map2 = new HashMap<>();
        for(int j = 0; j < t.length(); j++){
            char a = t.charAt(j);
            if(map2.containsKey(a)){
                map2.put(a,map2.get(a) + 1);
            }
            else{
                map2.put(a,1);
            }
    }
    boolean result = map1.equals(map2);
    if(result == true){
        return true;
    }
    else{
        return false;
    }
}
}
