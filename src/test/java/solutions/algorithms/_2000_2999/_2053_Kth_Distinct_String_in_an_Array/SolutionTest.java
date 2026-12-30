package solutions.algorithms._2000_2999._2053_Kth_Distinct_String_in_an_Array;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

class SolutionTest {

    private final Solution solution = new Solution();

    @Test
    void kthDistinct1() {
        String[] arr = new String[]{"d", "b", "c", "b", "c", "a"};
        int k = 2;
        String answer = solution.kthDistinct(arr, k);
        Assertions.assertThat(answer).isEqualTo("a");
    }

    @Test
    void kthDistinct2() {
        String[] arr = new String[]{"aaa", "aa", "a"};
        int k = 1;
        String answer = solution.kthDistinct(arr, k);
        Assertions.assertThat(answer).isEqualTo("aaa");
    }

    @Test
    void kthDistinct3() {
        String[] arr = new String[]{"a", "b", "a"};
        int k = 3;
        String answer = solution.kthDistinct(arr, k);
        Assertions.assertThat(answer).isEqualTo("");
    }
}