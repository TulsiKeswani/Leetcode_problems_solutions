class Solution {
    public int digSum(int n){
        int sum = 0;

        while(n != 0){
            int ld = n % 10;
            sum+=ld;
            n /= 10;
        }

        return sum;
    }
    public int addDigits(int num) {
        if(num < 10) return num;

        while(num >= 10){
            num = digSum(num);
        }

        return num;
    }
}