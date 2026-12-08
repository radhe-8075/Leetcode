
class Solution {
    public int findPeakElement(int[] nums) {

        int max = nums[0];
        int maxindex = 0;

        for (int i = 0; i < nums.length; i++) {

            if ((i == 0 || nums[i] > nums[i - 1]) &&
                (i == nums.length - 1 || nums[i] > nums[i + 1])) {

                max = nums[i];
                maxindex = i;
                return maxindex;
            }
        }

        return maxindex;
    }
}

