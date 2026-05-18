import java.util.HashMap;

public class Solution {

    // Check if pair exists
    public String twoSumExists(int[] nums, int target) {

        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < nums.length; i++) {

            int needed = target - nums[i];

            if(map.containsKey(needed)) {
                return "YES";
            }

            map.put(nums[i], i);
        }

        return "NO";
    }

    // Return indices of pair
    public int[] twoSumIndices(int[] nums, int target) {

        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < nums.length; i++) {

            int needed = target - nums[i];

            if(map.containsKey(needed)) {

                return new int[] { map.get(needed), i };
            }

            map.put(nums[i], i);
        }

        return new int[] { -1, -1 };
    }
}