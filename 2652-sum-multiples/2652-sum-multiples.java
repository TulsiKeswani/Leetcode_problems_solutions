class Solution {
    public int sumOfMultiples(int n) {

        // HashSet<Integer> s = new HashSet<>();

        // for(int i = 3; i <= n; i+=3){
        //     s.add(i);
        // }

        // for(int i = 5; i <= n; i+=5){
        //     s.add(i);
        // }

        // for(int i = 7; i <= n; i+=7){
        //     s.add(i);
        // }

        // int sum = 0;
        // for(int i : s){
        //     sum+=i;
        // }
        // return sum;


        int count3mul = n / 3;
        int count5mul = n / 5;
        int count7mul = n / 7;
        int count3and5mul = n / 15;
        int count3and7mul = n / 21;
        int count5and7mul = n / 35;
        int count3and5and7mul = n / 105;
        return 
        3 * ((count3mul * (count3mul+1)) / 2) + 
        5 * ((count5mul * (count5mul+1)) / 2) + 
        7 * ((count7mul * (count7mul+1)) / 2) -
        15 * ((count3and5mul * (count3and5mul+1)) / 2) -
        35 * ((count5and7mul * (count5and7mul+1)) / 2) -
        21 * ((count3and7mul * (count3and7mul+1)) / 2) +
        105 * ((count3and5and7mul * (count3and5and7mul+1)) / 2);
    }
}