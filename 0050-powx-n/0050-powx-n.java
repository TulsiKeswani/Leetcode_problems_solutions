class Solution {
    public double myPowUtil(double x,int n){
        if(n == 0) return 1;

        double halfPow = myPowUtil(x, n / 2);

        return halfPow * halfPow * ((n % 2 == 0) ? 1 : x);
    }
    public double myPow(double x, int n) {
        double pow = myPowUtil(x,Math.abs(n));

        return n < 0 ? 1.0 / pow : pow;
    }
}