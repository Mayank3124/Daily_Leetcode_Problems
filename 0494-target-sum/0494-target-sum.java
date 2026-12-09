class Solution {
    int ans = 0;
    public void back(int idx, int[] nums, int total){
        if(idx == nums.length){
            if(total == 0){
                ans++;
            }
            return;
        }
        back(idx+1, nums, total+ nums[idx]);
        back(idx+1, nums, total- nums[idx]);
        
    }
    public int findTargetSumWays(int[] nums, int target) {
        back(0, nums, target);
        return ans;
    }
}