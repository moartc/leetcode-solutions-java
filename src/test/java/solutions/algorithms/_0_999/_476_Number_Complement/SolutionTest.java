package solutions.algorithms._0_999._476_Number_Complement;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

class SolutionTest {

    private final Solution solution = new Solution();

    @Test
    void findComplement1() {
        int num = 5;
        int answer = solution.findComplement(num);
        Assertions.assertThat(answer).isEqualTo(2);
    }

    @Test
    void findComplement2() {
        int num = 1;
        int answer = solution.findComplement(num);
        Assertions.assertThat(answer).isEqualTo(0);
    }
}
