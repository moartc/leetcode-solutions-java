package solutions.algorithms._1000_1999._1961_Check_If_String_Is_a_Prefix_of_Array;

class Solution {
    public boolean isPrefixString(String s, String[] words) {

        int sI = 0;
        for (String word : words) {
            char[] currWord = word.toCharArray();
            for (int i = 0; i < currWord.length; i++) {
                char c = currWord[i];
                if (s.charAt(sI) == c) {
                    sI++;
                    if (sI == s.length()) {
                        return i == currWord.length - 1;
                    }
                } else {
                    return false;
                }
            }
        }
        return false;
    }
}