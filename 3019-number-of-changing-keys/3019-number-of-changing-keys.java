class Solution {
    public int countKeyChanges(String s) {
        int change = 0;
        int prev = -1;
        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
            int val;
            if(ch >= 'a' && ch <= 'z'){
                val = ch - 'a';
            }
            else{
                val = ch - 'A';
            }

            if(i == 0) {
                prev = val;
                continue;
            }
            if(val != prev){
                change++;
                prev = val;
            }
        }

        return change;
    }
}