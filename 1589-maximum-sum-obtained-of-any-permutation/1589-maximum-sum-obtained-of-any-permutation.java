class Solution {
    public int maxSumRangeQuery(int[] nums, int[][] req) {
        int diff[] = new int[nums.length];

        for(int i = 0; i < req.length; i++){
            int st = req[i][0];
            int end = req[i][1];

            diff[st]++;
            if(end != nums.length-1) diff[end+1]--;
        }

        for(int i = 1; i < diff.length; i++){
            diff[i] = diff[i] + diff[i-1];
        }
        int mc = 1000000007;
        Arrays.sort(diff);
        Arrays.sort(nums);
        long sum = 0;
        for(int i = 0; i < nums.length; i++){
            sum = sum +( ((long)(diff[i] % mc) * (nums[i] % mc)) % mc);
        }

        return (int)(sum % mc);
    }
}