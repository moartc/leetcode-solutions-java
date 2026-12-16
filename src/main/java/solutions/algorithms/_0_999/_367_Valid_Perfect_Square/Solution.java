package solutions.algorithms._0_999._367_Valid_Perfect_Square;

class Solution {

    public boolean isPerfectSquare(int num) {

        long min = 1;
        long max = Integer.MAX_VALUE;

        while (min <= max) {
            long mid = (min + max) / 2;
            long sq = mid * mid;
            if (sq == num) {
                return true;
            } else if (sq < num) {
                min = mid + 1;
            } else { //sq > num
                max = mid - 1;
            }
        }
        return false;
    }
}