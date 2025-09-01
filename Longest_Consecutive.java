import java.util.*;

public class Longest_Consecutive {
    public static int longestConsecutive(int[] nums) {
        if (nums.length == 0) return 0;

        Arrays.sort(nums); // Sort the array first
        int longest = 1;   // Denotes longest streak found
        int current = 1;   // Denotes current streak length

        // Now we iterate through the array
        for (int i = 0; i < nums.length - 1; i++) {
            if (nums[i] + 1 == nums[i + 1]) {
                current++; // Consecutive sequence continues as they differ by 1
            } else if (nums[i] != nums[i + 1]) {
                current = 1; // Counter resets to 1 if not consecutive (ignoring duplicates)
            }
            longest = Math.max(longest, current); // Update result comparing previous streak (if any) to current streak
        }

        return longest;
    }

    public static void main(String[] args) {
        int[] nums = {100, 4, 200, 1, 3, 2};
        System.out.println("Length of the longest consecutive subsequence: " + longestConsecutive(nums));
    }
}

