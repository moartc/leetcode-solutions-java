package solutions.algorithms._0_999._455_Assign_Cookies;

import java.util.Arrays;

class Solution {
    public int findContentChildren(int[] g, int[] s) {

        Arrays.sort(g);
        Arrays.sort(s);

        int si = s.length - 1;
        int gi = g.length - 1;

        int ctr = 0;
        while (si >= 0 && gi >= 0) {

            if (s[si] >= g[gi]) {
                si--;
                gi--;
                ctr++;
            } else {
                gi--;
            }
        }
        return ctr;
    }
}