/*
 * Contains Duplicate (Easy)
 * https://leetcode.com/problems/contains-duplicate/
 *
 * Approach: loop through the array and keep each number seen as a key in a
 * HashMap. If a number is already in the map, it repeats, so return true.
 * If the loop finishes, nothing repeated, so return false.
 *
 * Time:  O(n) on average
 * Space: O(n)
 */
import java.util.HashMap;
import java.util.Map;
class Solution {
    public boolean hasDuplicate(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i< nums.length;i++){
            boolean occured = map.containsKey(nums[i]);
            if (occured == false){
                map.put(nums[i],1);
            }
            else {
                return true;
            }
        }
        return false;
    }
}
