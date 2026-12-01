package solutions.algorithms._1000_1999._1201_Ugly_Number_III;

class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {

        long max = 2000000000; // max from constraints
        long min = Math.min(Math.min(a, b), c);

        int found = 0;

        while (max >= min) {
            long mid = (max - min) / 2 + min;
            long r = countAllLowerOrEqual(a, b, c, (int) mid);
            if (r < n) {
                min = mid + 1;
            } else if (r > n) {
                max = mid - 1;
            } else if (r == n) {
                found = (int) mid;
                max = mid - 1;
            }
        }
        return found;
    }

    long countAllLowerOrEqual(int a, int b, int c, int x) {

        long divOnlyByA = x / a;
        long divOnlyByB = x / b;
        long divOnlyByC = x / c;

        long divByAB = x / lcm(a, b);
        long divByAC = x / lcm(a, c);
        long divByBC = x / lcm(b, c);
        long toAdd = x / lcm(lcm(a, b), c);
        return divOnlyByA + divOnlyByB + divOnlyByC - divByAB - divByAC - divByBC + toAdd;
    }

    long lcm(long a, long b) {
        return a / gcd(a, b) * b;
    }

    long gcd(long a, long b) {
        while (b != 0) {
            long r = a % b;
            a = b;
            b = r;
        }
        return a;
    }
}