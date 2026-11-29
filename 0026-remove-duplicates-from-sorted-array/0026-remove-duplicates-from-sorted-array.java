class Solution {
    public int removeDuplicates(int[] nums) {
        int cm = 1;
        int k = 1;
        while(cm < nums.length){
            if(nums[cm] != nums[cm-1]){
                nums[k] = nums[cm];
                k++;
            }
            cm++;
            }
        return k;
    }
}