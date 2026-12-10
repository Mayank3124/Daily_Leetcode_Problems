class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i = 0; i < nums.length; i++){
            map.put(nums[i],i);
        }

        for(int[] operat : operations){
            map.put(operat[1],map.get(operat[0]));
            map.remove(operat[0]);
        }

        
        for(int key : map.keySet()){
            nums[map.get(key)] = key;
        }

        return nums;

    }
}