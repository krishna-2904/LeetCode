class Solution {
    public int[] sortArrayByParity(int[] nums) {
        int e = 0;
        int o = nums.length-1;
        for(int i = 0;i<nums.length;i++){
            if(o<=i)
                break;
            if(nums[i]%2==1){
                int t = nums[i];
                nums[i] = nums[o];
                nums[o] = t;
                o--;
                i--;
            }
        }
        return nums;
    }
}