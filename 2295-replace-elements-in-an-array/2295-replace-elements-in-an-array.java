class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i = 0; i < nums.length; i++){
            map.put(nums[i],i);
        }

        for(int[] operat : operations){
            map.put(operat[1],map.get(operat[0]));
            nums[map.get(operat[1])] = operat[1];
        }

        

        return nums;

    }
}