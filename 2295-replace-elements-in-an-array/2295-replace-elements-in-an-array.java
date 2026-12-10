class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Integer[] count = new Integer[1000001];

        for(int i = 0; i < nums.length; i++){
            count[nums[i]] = i;
        }

        for(int[] op : operations){
            count[op[1]] = count[op[0]];
            count[op[0]] = null;
        }

        for(int i = 0; i < 1000001; i++){
            if(count[i] != null){
                nums[count[i]] = i;
            }
        }

        return nums;

    }
}