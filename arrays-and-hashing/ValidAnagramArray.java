/*
 * Valid Anagram (Easy) - approach 2: one count array
 * https://leetcode.com/problems/valid-anagram/
 *
 * Approach: if the lengths differ, return false. Otherwise use one int[26],
 * with a slot per lowercase letter (c - 'a'). Add 1 for each character in s,
 * then subtract 1 for each character in t. If a count goes below 0, t has more
 * of that letter than s, so return false. Since the lengths are equal, any
 * mismatch must push some count below 0, so no final check is needed.
 *
 * Time:  O(n)
 * Space: O(1), the array is always 26 slots
 *
 * Works for lowercase English letters only. For other characters, see the
 * HashMap version in ValidAnagram.java.
 */
class Solution {
    public boolean isAnagram(String s, String t) {
        int[] numbers = new int[26];
        if (s.length() != t.length()) {
            return false;
        }
        for (int i = 0; i < s.length(); i++) {
            int temp = s.charAt(i) - 'a';
            numbers[temp] += 1;
        }
        for (int j = 0; j < s.length(); j++) {
            int temp2 = t.charAt(j) - 'a';
            numbers[temp2] -= 1;
            int count = numbers[temp2];
            if (count < 0) {
                return false;
            }
        }
        return true;
    }
}
