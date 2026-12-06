class Solution {
    public int[] simulateArray(int[] nums, int k) {
        int n = nums.length;
        while(k != 0){
            int prev = nums[0];

            for(int i = 0; i < n; i++){
                int change = 0;
                if(i > 0 && nums[i] > prev){
                    change+=1;
                }
                if(i < nums.length-1 && nums[i] <= nums[i+1]){
                    change-=1;
                }
                prev = nums[i];
                nums[i] += change;
            }
         
            k--;
        }

        return nums;
    }
}