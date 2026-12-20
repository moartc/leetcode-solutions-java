package solutions.algorithms._2000_2999._2104_Sum_of_Subarray_Ranges;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

class SolutionTest {

    private final Solution solution = new Solution();

    @Test
    void subArrayRanges1() {
        int[] nums = new int[]{1, 2, 3};
        long answer = solution.subArrayRanges(nums);
        Assertions.assertThat(answer).isEqualTo(4);
    }

    @Test
    void subArrayRanges2() {
        int[] nums = new int[]{1, 3, 3};
        long answer = solution.subArrayRanges(nums);
        Assertions.assertThat(answer).isEqualTo(4);
    }

    @Test
    void subArrayRanges3() {
        int[] nums = new int[]{4, -2, -3, 4, 1};
        long answer = solution.subArrayRanges(nums);
        Assertions.assertThat(answer).isEqualTo(59);
    }
}