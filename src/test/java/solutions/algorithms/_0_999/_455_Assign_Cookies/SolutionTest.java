package solutions.algorithms._0_999._455_Assign_Cookies;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

class SolutionTest {

    private final Solution solution = new Solution();

    @Test
    void findContentChildren1() {
        int[] g = new int[]{1, 2, 3};
        int[] s = new int[]{1, 1};
        int answer = solution.findContentChildren(g, s);
        Assertions.assertThat(answer).isEqualTo(1);
    }

    @Test
    void findContentChildren2() {
        int[] g = new int[]{1, 2};
        int[] s = new int[]{1, 2, 3};
        int answer = solution.findContentChildren(g, s);
        Assertions.assertThat(answer).isEqualTo(2);
    }
}