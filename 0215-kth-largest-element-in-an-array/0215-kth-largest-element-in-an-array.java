class Solution {
    public int findKthLargest(int[] nums, int k) {
        // Approach 1
        // Arrays.sort(nums);

        // return nums[nums.length-k];

        // Approach2 --> PriorityQueue

        PriorityQueue<Integer> q = new PriorityQueue<>();


        for(int i = 0; i < nums.length; i++){
            q.add(nums[i]);


            if(q.size() > k) q.remove();
        }

        return q.remove();
    }
}