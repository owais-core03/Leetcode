class Solution {
    public int removeDuplicates(int[] nums) {
        int cm = 1;
        int off = 0;
        int k = 1;
        while(cm < nums.length){
            if(nums[cm] == nums[cm-1]){
                cm++;
                continue;
            }
            else{
               nums[off+1] = nums[cm];
               off++;
            k++;
            cm++;
            }
        }
        return k;
    }
}