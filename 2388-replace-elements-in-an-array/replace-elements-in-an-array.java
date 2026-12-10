
import java.util.*;

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {

        HashMap<Integer, Integer> hash = new HashMap<>();

        
        for(int i = 0; i < nums.length; i++) {
            hash.put(nums[i], i);
        }

       
        for(int i = 0; i < operations.length; i++) {

            int oldValue = operations[i][0];
            int newValue = operations[i][1];

            int index = hash.get(oldValue);

            nums[index] = newValue;

            hash.remove(oldValue);
            hash.put(newValue, index);
        }

        return nums;
    }
}
