package solutions.algorithms._1000_1999._1791_Find_Center_of_Star_Graph;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

class SolutionTest {

    private final Solution solution = new Solution();

    @Test
    void findCenter1() {
        int[][] edges = new int[][]{{1, 2}, {2, 3}, {4, 2}};
        int answer = solution.findCenter(edges);
        Assertions.assertThat(answer).isEqualTo(2);
    }

    @Test
    void findCenter2() {
        int[][] edges = new int[][]{{1, 2}, {5, 1}, {1, 3}, {1, 4}};
        int answer = solution.findCenter(edges);
        Assertions.assertThat(answer).isEqualTo(1);
    }
}