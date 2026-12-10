class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i = 0; i < nums.length; i++){
            map.put(nums[i],i);
        }

        for(int[] operat : operations){
            int i = map.get(operat[0]);
            map.put(operat[1],i);
            nums[i] = operat[1];
            map.remove(operat[0]);
        }

        

        return nums;

    }
}