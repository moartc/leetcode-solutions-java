package solutions.algorithms._0_999._367_Valid_Perfect_Square;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

class SolutionTest {

    private final Solution solution = new Solution();

    @Test
    void isPerfectSquare1() {
        int num = 16;
        boolean answer = solution.isPerfectSquare(num);
        Assertions.assertThat(answer).isTrue();
    }

    @Test
    void isPerfectSquare2() {
        int num = 14;
        boolean answer = solution.isPerfectSquare(num);
        Assertions.assertThat(answer).isFalse();
    }

    @Test
    void isPerfectSquare3() {
        int num = 1073741824; // 2^30
        boolean answer = solution.isPerfectSquare(num);
        Assertions.assertThat(answer).isTrue();
    }

    @Test
    void isPerfectSquare4() {
        int num = 2147395600;
        boolean answer = solution.isPerfectSquare(num);
        Assertions.assertThat(answer).isTrue();
    }
}