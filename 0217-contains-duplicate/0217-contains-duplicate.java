class Solution {
    public boolean containsDuplicate(int[] nums) {
        HashMap<Integer , Integer> ravi = new HashMap<>();
        for(int i = 0; i < nums.length;i++){
        if(ravi.containsKey(nums[i])){
            return true;
        }
        ravi.put(nums[i] , 1);
        }
        return false;
    }
}