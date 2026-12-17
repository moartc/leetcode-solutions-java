package solutions.algorithms._3000_3999._3872_Longest_Arithmetic_Sequence_After_Changing_At_Most_One_Element;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

class SolutionTest {

    private final Solution solution = new Solution();

    @Test
    void longestArithmetic1() {
        int[] nums = new int[]{9, 7, 5, 10, 1};
        int answer = solution.longestArithmetic(nums);
        Assertions.assertThat(answer).isEqualTo(5);
    }

    @Test
    void longestArithmetic2() {
        int[] nums = new int[]{1, 2, 6, 7};
        int answer = solution.longestArithmetic(nums);
        Assertions.assertThat(answer).isEqualTo(3);
    }

    @Test
    void longestArithmetic3() {
        int[] nums = new int[]{1, 1, 2, 3};
        int answer = solution.longestArithmetic(nums);
        Assertions.assertThat(answer).isEqualTo(4);
    }

    @Test
    void longestArithmetic4() {
        int[] nums = new int[]{1, 1, 1, 2};
        int answer = solution.longestArithmetic(nums);
        Assertions.assertThat(answer).isEqualTo(4);
    }

    @Test
    void longestArithmetic5() {
        int[] nums = new int[]{1, 1, 3, 2};
        int answer = solution.longestArithmetic(nums);
        Assertions.assertThat(answer).isEqualTo(3);
    }

    @Test
    void longestArithmetic6() {
        int[] nums = new int[]{19334, 19334, 24488, 58213, 19334, 19334, 19334, 19334, 19334, 19334};
        int answer = solution.longestArithmetic(nums);
        Assertions.assertThat(answer).isEqualTo(7);
    }

    @Test
    void longestArithmetic7() {
        int[] nums = new int[]{1, 1, 1, 1};
        int answer = solution.longestArithmetic(nums);
        Assertions.assertThat(answer).isEqualTo(4);
    }

    @Test
    void longestArithmetic8() {
        int[] nums = new int[]{79734, 13414, 52866, 11223, 46264, 42963};
        int answer = solution.longestArithmetic(nums);
        Assertions.assertThat(answer).isEqualTo(4);
    }

}