package solutions.algorithms._3000_3999._3872_Longest_Arithmetic_Sequence_After_Changing_At_Most_One_Element;

class Solution {
    public int longestArithmetic(int[] nums) {

        int[] left = new int[nums.length];
        int[] right = new int[nums.length];

        left[0] = 1;
        left[1] = 2;
        for (int i = 2; i < nums.length; i++) {
            int prevDiff = nums[i - 2] - nums[i - 1];
            int currDiff = nums[i - 1] - nums[i];
            if (prevDiff == currDiff) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 2;
            }
        }

        right[nums.length - 1] = 1;
        right[nums.length - 2] = 2;
        for (int i = nums.length - 3; i >= 0; i--) {
            int prevDiff = nums[i + 1] - nums[i + 2];
            int currDiff = nums[i] - nums[i + 1];
            if (prevDiff == currDiff) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 2;
            }
        }

        int best = 1;
        for (int i = 0; i < nums.length; i++) {
            // always left and right, because why not
            if( i > 0 && i < nums.length-1) {
                best = Math.max(best, left[i] + 1);
                best = Math.max(best, right[i] + 1);
            }

            if (i == 0) {
                // I can take right
                best = Math.max(best, right[i + 1] + 1);
            } else if (i == nums.length - 1) {
                best = Math.max(best, left[i - 1] + 1);
            } else if (i == 1) {
                // one val on the left
                int diffOnTheRight = nums[i + 1] - nums[i + 2];
                int valOnTheLeft = nums[i - 1];
                if (valOnTheLeft - 2 * diffOnTheRight == nums[i + 1]) {
                    best = Math.max(best, right[i + 1] + 2);
                }
            } else if (i == nums.length - 2) {
                int diffOnTheLeft = nums[i - 2] - nums[i - 1];
                int valOnTheLeft = nums[i - 1];
                if (valOnTheLeft - 2 * diffOnTheLeft == nums[i + 1]) {
                    best = Math.max(best, left[i - 1] + 2);
                }
            } else { // somewhere inside

                int diffOnTheRight = nums[i + 1] - nums[i + 2];
                int valOnTheLeft = nums[i - 1];
                if (valOnTheLeft - 2 * diffOnTheRight == nums[i + 1]) {
                    best = Math.max(best, right[i + 1] + 2);
                }
                int diffOnTheLeft = nums[i - 2] - nums[i - 1];
                int valOnTheLeft2 = nums[i - 1];
                if (valOnTheLeft2 - 2 * diffOnTheLeft == nums[i + 1]) {
                    best = Math.max(best, left[i - 1] + 2);
                }

                int leftDiff = nums[i - 2] - nums[i - 1];
                int rightDiff = nums[i + 1] - nums[i + 2];
                if (leftDiff == rightDiff && nums[i - 1] - 2 * leftDiff == nums[i + 1]) {
                    best = Math.max(best, left[i - 1] + right[i + 1] + 1);
                }
            }
        }
        return best;
    }
}