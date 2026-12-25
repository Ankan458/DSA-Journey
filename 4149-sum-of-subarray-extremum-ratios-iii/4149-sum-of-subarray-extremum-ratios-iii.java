class Solution {
    public long extremumRatioSum(int[] nums) {
        long sum = 0;
        int run = 0;

        for(int i = 0; i < nums.length; i++) {
            if(i > 0 && nums[i] == nums[i - 1]) run++;
            else run = 1;

            sum += run;
        }

        return sum;
    }
}