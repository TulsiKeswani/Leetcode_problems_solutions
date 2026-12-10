class Solution {
    public int[] sortedSquares(int[] nums) {
        int n = nums.length;
        int ans[] = new int[nums.length];
        int k = n-1;

        int i = 0;
        int j = n-1;

        while(i <= j){
            int val1 = Math.abs(nums[i]);
            int val2 = Math.abs(nums[j]);


            if(val1 <= val2){
                ans[k] = val2 * val2;
                k--;
                j--;
            }
            else{
                ans[k] = val1 * val1;
                k--;
                i++;
            }
        }

        return ans;
    }
}