import java.util.*;
class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> table = new HashMap<>();

        for(int i=0; i<nums.length; i++){
            table.put(nums[i],i);
        }

        for(int i=0; i<operations.length; i++){

            int index = table.get(operations[i][0]);
            nums[index] = operations[i][1];

            table.remove(operations[i][0]);
            table.put(operations[i][1], index);
        }
        return nums;
    }
}