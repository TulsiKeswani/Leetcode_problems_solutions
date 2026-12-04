class Solution {
    public int sumOfMultiples(int n) {
        HashSet<Integer> s = new HashSet<>();

        for(int i = 3; i <= n; i+=3){
            s.add(i);
        }

        for(int i = 5; i <= n; i+=5){
            s.add(i);
        }

        for(int i = 7; i <= n; i+=7){
            s.add(i);
        }

        int sum = 0;
        for(int i : s){
            sum+=i;
        }
        return sum;
    }
}