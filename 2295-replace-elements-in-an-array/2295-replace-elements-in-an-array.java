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

        int[] ans = new int[nums.length];
        for(int key : map.keySet()){
            ans[map.get(key)] = key;
        }

        return ans;

    }
}