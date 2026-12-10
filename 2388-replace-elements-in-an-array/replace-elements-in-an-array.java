class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i = 0;i<nums.length;i++){
            map.put(nums[i],i);
        }
        for(int i = 0;i<operations.length;i++){
            int a = operations[i][0];
            int b = operations[i][1];
            int t = map.get(a);
            map.remove(a);
            map.put(b,t);
        }
        for(int n:map.keySet()){
            nums[map.get(n)] = n;
        }
        return nums;
    }
}