package solutions.algorithms._0_999._476_Number_Complement;

class Solution {

    public int findComplement(int num) {

        int pow = 1;
        int answer = 0;
        while (num != 0) {
            int r = num % 2;
            if (r == 0) {
                answer += (pow);
            } else {
                answer += 0;
            }
            pow <<= 1;
            num /= 2;
        }
        return answer;
    }
}
