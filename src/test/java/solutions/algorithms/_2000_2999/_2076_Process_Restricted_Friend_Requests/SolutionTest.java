package solutions.algorithms._2000_2999._2076_Process_Restricted_Friend_Requests;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

class SolutionTest {


    private final Solution solution = new Solution();

    @Test
    void friendRequests1() {
        int n = 3;
        int[][] restrictions = new int[][]{{0, 1}};
        int[][] requests = new int[][]{{0, 2}, {2, 1}};
        boolean[] answer = solution.friendRequests(n, restrictions, requests);
        Assertions.assertThat(answer).containsExactly(true, false);
    }

    @Test
    void friendRequests2() {
        int n = 3;
        int[][] restrictions = new int[][]{{0, 1}};
        int[][] requests = new int[][]{{1, 2}, {0, 2}};
        boolean[] answer = solution.friendRequests(n, restrictions, requests);
        Assertions.assertThat(answer).containsExactly(true, false);
    }


    @Test
    void friendRequests3() {
        int n = 5;
        int[][] restrictions = new int[][]{{0, 1}, {1, 2}, {2, 3}};
        int[][] requests = new int[][]{{0, 4}, {1, 2}, {3, 1}, {3, 4}};
        boolean[] answer = solution.friendRequests(n, restrictions, requests);
        Assertions.assertThat(answer).containsExactly(true, false, true, false);
    }
}