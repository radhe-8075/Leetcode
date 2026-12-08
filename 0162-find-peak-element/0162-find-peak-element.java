class Solution {
    public int findPeakElement(int[] nums) {
      int max=nums[0];
      int maxindex=0;
      for(int i=1; i<nums.length; i++){
        if(nums[i]>max){
            max=nums[i];
            maxindex=i;
        }
      }
         return maxindex;
      }
    }
