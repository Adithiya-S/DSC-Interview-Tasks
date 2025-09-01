public class Subarray_Sum {
    // Returns how many contiguous subarrays sum up to k
    public static int subarraySum(int[] nums, int k) {
        int n = nums.length;
        int count = 0;

        // Outer loop picks start index
        for (int i = 0; i < n; i++) {
            int sum = 0; // reset for each new start

            // Inner loop extends subarray to the right
            for (int j = i; j < n; j++) {
                sum += nums[j]; // grow the running sum
                if (sum == k) {
                    count++; // found one
                }
            }
        }

        return count;
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 3};
        int k = 3;
        System.out.println("Count of valid subarrays: " + subarraySum(nums, k));
    }
}
