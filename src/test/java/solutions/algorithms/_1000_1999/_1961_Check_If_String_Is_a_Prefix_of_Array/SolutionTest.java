package solutions.algorithms._1000_1999._1961_Check_If_String_Is_a_Prefix_of_Array;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

class SolutionTest {

    private final Solution solution = new Solution();

    @Test
    void isPrefixString1() {
        String s = "iloveleetcode";
        String[] words = new String[]{"i", "love", "leetcode", "apples"};
        boolean answer = solution.isPrefixString(s, words);
        Assertions.assertThat(answer).isTrue();
    }

    @Test
    void isPrefixString2() {
        String s = "iloveleetcode";
        String[] words = new String[]{"apples", "i", "love", "leetcode"};
        boolean answer = solution.isPrefixString(s, words);
        Assertions.assertThat(answer).isFalse();
    }

    @Test
    void isPrefixString3() {
        String s = "a";
        String[] words = new String[]{"aa", "aaaa", "banana"};
        boolean answer = solution.isPrefixString(s, words);
        Assertions.assertThat(answer).isFalse();
    }

    @Test
    void isPrefixString4() {
        String s = "ccccccccc";
        String[] words = new String[]{"c", "cc"};
        boolean answer = solution.isPrefixString(s, words);
        Assertions.assertThat(answer).isFalse();
    }
}