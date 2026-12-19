class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> ravi = new HashMap<>();
        for(int i = 0; i < nums.length;i++){
            int com = target - nums[i];

            if(ravi.containsKey(com)){
                return new int[]{ravi.get(com) , i};
            }
            ravi.put(nums[i] , i);
        }
         return new int[]{};
    }
}