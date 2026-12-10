import java.util.*;
class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> table = new HashMap<>();

        for(int i=0; i<nums.length; i++){
            table.put(nums[i],i);
        }

        for(int i=0; i<operations.length; i++){
            int num = operations[i][0];
            int rep = operations[i][1];

            int index = table.get(num);
            nums[index] = rep;

            table.remove(num);
            table.put(rep, index);
        }
        return nums;
    }
}