class Solution {
    public int differenceOfSums(int n, int m) {
        int multipleOfm = n / m;
        int num1 = (n * (n + 1)) / 2;
        int num2 = m * ((multipleOfm * (multipleOfm + 1)) / 2);
        return num1 - num2 * 2;
    }
}