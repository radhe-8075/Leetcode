import java.util.*;

class Solution {
    public String getPermutation(int n, int k) {

        List<Integer> nums = new ArrayList<>();

        // Store numbers from 1 to n
        for (int i = 1; i <= n; i++) {
            nums.add(i);
        }

        // Calculate (n-1)!
        int fact = 1;

        for (int i = 1; i < n; i++) {
            fact = fact * i;
        }

        // Convert k into zero-based indexing
        k--;

        StringBuilder ans = new StringBuilder();

        for (int i = n; i >= 1; i--) {

            // Find the index of the required number
            int index = k / fact;

            // Add that number to answer
            ans.append(nums.get(index));

            // Remove the selected number
            nums.remove(index);

            // Update k for the next group
            k = k % fact;

            // Update factorial
            if (i > 1) {
                fact = fact / (i - 1);
            }
        }

        return ans.toString();
    }
}