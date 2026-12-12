
class Solution {
    public boolean canMakeSubsequence(String s, String t) {

        int n = s.length();
        int m = t.length();

        int[] left = new int[n + 1];
        int[] right = new int[n + 1];

        // Find earliest positions for matching prefix
        left[0] = 0;

        for (int i = 0; i < n; i++) {
            int j = left[i];

            while (j < m && t.charAt(j) != s.charAt(i)) {
                j++;
            }

            if (j == m) {
                left[i + 1] = m + 1;
            } else {
                left[i + 1] = j + 1;
            }
        }

        // Find latest positions for matching suffix
        right[n] = m;

        for (int i = n - 1; i >= 0; i--) {
            int j = right[i + 1] - 1;

            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }

            right[i] = j;
        }

        // Check if s is already a subsequence
        if (left[n] <= m) {
            return true;
        }

        // Try replacing each character once
        for (int i = 0; i < n; i++) {
            if (left[i] < right[i + 1]) {
                return true;
            }
        }

        return false;
    }
}


