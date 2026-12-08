class Solution {
    public int minimumAverageDifference(int[] nums) {
        int ans = 0;
        long[] prefix = new long[nums.length];
        long[] suffix = new long[nums.length];

        prefix[0] = nums[0];
        for(int i=1; i<nums.length; i++){
            prefix[i] = nums[i]+prefix[i-1];
        }

        suffix[nums.length-1] = nums[nums.length-1];
        for(int i=nums.length-2; i>=0; i--){
            suffix[i] = nums[i] + suffix[i+1];
        }
        long temp = Long.MAX_VALUE;
        
        for(int i=0; i<nums.length; i++){

            long left = prefix[i] / (i+1);

            long right = 0;

            if(i != nums.length-1){
                right = suffix[i+1] / (nums.length - i - 1);
            }

            long cal = Math.abs(left - right);

            if(cal < temp){
                ans = i;
                temp = cal;
            }
        }

        return ans;

    }
}