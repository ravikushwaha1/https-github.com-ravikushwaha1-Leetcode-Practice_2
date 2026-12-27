class Solution {
    public boolean isPalindrome(String s) {
        String ravi = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        int left = 0;
        int right = ravi.length() - 1;

        while (left < right) {
            // char ch = ravi.charAt(left);
            // ravi.charAt(left) = ravi.charAt(right);
            // ravi.charAt(right) = ch;
            // left++;
            // right--;

            if (ravi.charAt(left) != ravi.charAt(right)) {
                return false;
            } else {
                // return true;
                left++;
                right--;
            }

        }
        return true;

    }
}
//Time Complexity :- 0(n)
//Space Complexity :- 0(n)