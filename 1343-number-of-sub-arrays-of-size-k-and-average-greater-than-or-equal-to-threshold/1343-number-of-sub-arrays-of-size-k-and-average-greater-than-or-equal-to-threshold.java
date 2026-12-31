class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int sum = 0;
        int count = 0;

         // Calculate first window
        for (int i = 0; i < k; i++) {
            sum = sum + arr[i];
        }

        // Check first window
        if (sum / k >= threshold) {
            count++;
        }
         // Slide the window
        for (int i = k; i < arr.length; i++) {
            sum = sum - arr[i - k] + arr[i];
            if (sum / k >= threshold) {
                count++;
            }
        }
        return count;

    }
}
