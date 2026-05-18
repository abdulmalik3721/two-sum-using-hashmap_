<img width="1402" height="1122" alt="ChatGPT Image May 18, 2026, 01_25_10 PM" src="https://github.com/user-attachments/assets/887e8226-0555-4d50-aa10-c36fed7afc02" />
# two-sum-using-hashmap_
Java implementation of the Two Sum problem using HashMap for optimized lookup and fast performance.

# Two Sum Using HashMap in Java

Example:
Input:
nums = [2, 7, 11, 15]
target = 9

Output:
YES

Because 2 + 7 = 9

---

## Approach Used
This solution uses the HashMap data structure for efficient lookup.

### Logic
- Traverse the array.
- For every element, calculate:

needed = target - currentElement

- Check if the needed value already exists in the HashMap.
- If it exists, return YES.
- Otherwise, store the current element in the HashMap.

---

## Time Complexity
O(n)

## Space Complexity
O(n)

---

## Java Code

```java
import java.util.HashMap;

public class Solution {

    public String twoSumExists(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int needed = target - nums[i];

            if (map.containsKey(needed)) {
                return "YES";
            }

            map.put(nums[i], i);
        }

        return "NO";
    }

    public static void main(String[] args) {
        Solution obj = new Solution();

        int[] nums = {2, 7, 11, 15};
        int target = 9;

        System.out.println(obj.twoSumExists(nums, target));
    }
}<img width="1402" height="1122" alt="ChatGPT Image May 18, 2026, 01_25_10 PM" src="https://github.com/user-attachments/assets/901df266-4ecf-4bc7-a3c5-31b060170d68" />

Why HashMap?

HashMap provides O(1) average lookup time, making the solution much faster than the brute-force approach.

Learning Outcomes
HashMap usage in Java
Optimized searching
Time complexity improvement
DSA interview preparation
Author

Abdul Malik
