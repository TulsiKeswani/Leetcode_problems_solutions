class Solution {
    public int[] simulateArray(int[] nums, int k) {
        int n = nums.length;
        int update[] = Arrays.copyOf(nums,n);
        while(k != 0){
            for(int i = 0; i < n; i++){
                int change = 0;
                if(i > 0 && nums[i] > nums[i-1]){
                    change+=1;
                }
                if(i < nums.length-1 && nums[i] <= nums[i+1]){
                    change-=1;
                }
                
                update[i] += change;
            }

            nums = Arrays.copyOf(update,n);
         
            k--;
        }

        return nums;
    }
}