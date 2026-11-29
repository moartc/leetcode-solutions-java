package solutions.algorithms._2000_2999._2076_Process_Restricted_Friend_Requests;

class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {

        int[] parents = new int[n];
        int[] ranks = new int[n];

        for (int i = 0; i < parents.length; i++) {
            parents[i] = i;
        }
        boolean[] answer = new boolean[requests.length];

        x:
        for (int i = 0; i < requests.length; i++) {
            int[] request = requests[i];
            int a = request[0];
            int b = request[1];

            int pA = find(a, parents);
            int pB = find(b, parents);

            for (int[] restriction : restrictions) {
                int r0 = restriction[0];
                int r1 = restriction[1];

                int p0 = find(r0, parents);
                int p1 = find(r1, parents);

                if ((pA == p0 && pB == p1) || (pA == p1 && pB == p0)) {
                    // blocked
                    answer[i] = false;
                    continue x;
                }
            }
            union(a, b, parents, ranks);
            answer[i] = true;
        }

        return answer;
    }

    void union(int a, int b, int[] parents, int[] ranks) {
        int p1 = find(a, parents);
        int p2 = find(b, parents);
        if (p1 == p2) {
            return;
        }
        int r1 = ranks[p1];
        int r2 = ranks[p2];
        if (r1 < r2) {
            parents[p1] = p2;
        } else if (r1 > r2) {
            parents[p2] = p1;
        } else { // r1 == r2
            parents[p1] = p2;
            ranks[p2]++;
        }
    }

    int find(int a, int[] parents) {
        if (parents[a] != a) {
            parents[a] = find(parents[a], parents);
        }
        return parents[a];
    }
}