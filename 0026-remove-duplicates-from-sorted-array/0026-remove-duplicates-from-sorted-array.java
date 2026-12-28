class Solution {
    public int removeDuplicates(int[] nums) {
        int left=0;
        for(int r=1;r<nums.length;r++){
            if(nums[left]!=nums[r]){
                left++;
                nums[left]=nums[r];
            }
        }
        return left+1;
    }
}