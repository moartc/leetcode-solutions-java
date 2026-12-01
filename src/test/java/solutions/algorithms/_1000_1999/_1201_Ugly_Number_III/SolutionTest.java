package solutions.algorithms._1000_1999._1201_Ugly_Number_III;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

class SolutionTest {

    private final Solution solution = new Solution();

    @Test
    void nthUglyNumber1() {
        int n = 3;
        int a = 2;
        int b = 3;
        int c = 5;
        int answer = solution.nthUglyNumber(n, a, b, c);
        Assertions.assertThat(answer).isEqualTo(4);
    }

    @Test
    void nthUglyNumber2() {
        int n = 4;
        int a = 2;
        int b = 3;
        int c = 4;
        int answer = solution.nthUglyNumber(n, a, b, c);
        Assertions.assertThat(answer).isEqualTo(6);
    }

    @Test
    void nthUglyNumber3() {
        int n = 5;
        int a = 2;
        int b = 11;
        int c = 13;
        int answer = solution.nthUglyNumber(n, a, b, c);
        Assertions.assertThat(answer).isEqualTo(10);
    }

    @Test
    void nthUglyNumber4() {
        int n = 1;
        int a = 1;
        int b = 1;
        int c = 1;
        int answer = solution.nthUglyNumber(n, a, b, c);
        Assertions.assertThat(answer).isEqualTo(1);
    }
}