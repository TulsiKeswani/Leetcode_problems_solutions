class Solution {


    public String reverseVowels(String s) {
        StringBuilder sb = new StringBuilder(s);
       
        int i = 0;
        int j = s.length()-1;

        while(i < j){
            char ch1 = s.charAt(i);
            char ch2 = s.charAt(j);

            char smch1 = Character.toLowerCase(ch1);
            char smch2 = Character.toLowerCase(ch2);
            
            if(smch1 != 'a' && smch1 != 'e' && smch1 != 'i' && smch1 != 'o' && smch1 != 'u'){
                i++;
            }
            else if(smch2 != 'a' && smch2 != 'e' && smch2 != 'i' && smch2 != 'o' && smch2 != 'u'){
                j--;
            }
            else{
                char temp = sb.charAt(i);
                sb.setCharAt(i,sb.charAt(j));
                sb.setCharAt(j,temp);
                i++;
                j--;
            }
    
        }

        return sb.toString();
    }
}