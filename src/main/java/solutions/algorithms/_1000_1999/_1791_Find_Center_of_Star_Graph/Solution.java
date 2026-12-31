package solutions.algorithms._1000_1999._1791_Find_Center_of_Star_Graph;

class Solution {
    public int findCenter(int[][] edges) {

        // in 2 edges, one number occurs twice -> this is the center
        int[] firstEdge = edges[0];
        int[] secondEdge = edges[1];

        if (firstEdge[0] == secondEdge[0] || firstEdge[0] == secondEdge[1]) {
            return firstEdge[0];
        } else {
            return firstEdge[1];
        }
    }
}