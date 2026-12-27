class Solution {
    public int removeDuplicates(int[] nums) {
        int count = 1;
        int left = 0;
        int right = 1;
        while (right < nums.length) {
            if (nums[left] == nums[right]) {
                
                right++;

            } else {
                left++;
                nums[left] =  nums[right];
                count++;
                right++;
            }
        }
        return count;

    }
}
