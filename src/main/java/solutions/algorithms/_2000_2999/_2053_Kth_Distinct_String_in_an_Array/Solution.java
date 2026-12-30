package solutions.algorithms._2000_2999._2053_Kth_Distinct_String_in_an_Array;

import java.util.HashMap;
import java.util.Map;

class Solution {
    public String kthDistinct(String[] arr, int k) {

        Map<String, Integer> stringCounter = new HashMap<>();
        for (String s : arr) {
            Integer currentCounter = stringCounter.getOrDefault(s, 0);
            stringCounter.put(s, currentCounter + 1);
        }

        int distinctCtr = 0;
        for (String s : arr) {
            if (stringCounter.get(s) == 1) {
                distinctCtr++;
            }
            if (distinctCtr == k) {
                return s;
            }
        }
        return "";
    }
}