package solutions.algorithms._2000_2999._2104_Sum_of_Subarray_Ranges;

class Solution {


    /*
    for a subarray of size 1, the result is always 0 -> I can skip it
     */
    public long subArrayRanges(int[] nums) {

        long sum = 0;
        for (int i = 0; i < nums.length; i++) {
            int min = nums[i];
            int max = nums[i];
            for (int j = i + 1; j < nums.length; j++) {
                min = Math.min(min, nums[j]);
                max = Math.max(max, nums[j]);
                int v = max - min;
                sum += v;
            }
        }
        return sum;
    }
}