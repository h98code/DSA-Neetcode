class Solution {
    public int firstMissingPositive(int[] nums) {
        for(int i=0; i<nums.length; i++) {
            if(nums[i] < 0) nums[i] = 0;
        }

        int len = nums.length;

        for(int i=0; i<len; i++) {
            int val = Math.abs(nums[i]);

            if(val >= 1 && val <= len) {
                if(nums[val - 1] == 0) {
                    nums[val - 1] = -(len + 1);
                } else if (nums[val - 1] > 0){
                    nums[val - 1] = -nums[val - 1];
                }
            }
        }

        for(int i=0; i<len; i++) {
            if(nums[i] >= 0) return i + 1;
        }

        return len + 1;
    }
}