class Solution {
    public int firstMissingPositive(int[] nums) {
        // for loop start with 1 and traverse the array. O(L^2) O(1) 

        /* sort the array and then find the index of the first occurance of a +ve num. and then compare 
            every el with numPtr starting with 1
            O(N logN) O(N)
        */

        // put all the positive elements in a set and then start checking with 1 => O(L) O(L)
        // Set<Integer> set = new HashSet<>();
        // for(int el : nums) {
        //     if(el > 0) set.add(el);
        // }

        // int sz = set.size();

        // for(int i=1; i<=sz + 1; i++) {
        //     if(!set.contains(i)) return i;
        // }
        // return 1;

        Arrays.sort(nums);

        for(int i=0; i<nums.length; i++) {
            if(nums[i] > 0) {
                //return the ans from here
                if(nums[i] == 1) {
                    int ptr = i;

                    while(ptr < nums.length - 1) {
                        if(nums[ptr + 1] == nums[ptr] || nums[ptr + 1] == nums[ptr] + 1) {
                            ptr++;
                            continue;
                        } else {
                            return nums[ptr] + 1;
                        }
                    }

                    return nums[ptr] + 1;
                    
                } else {
                    return 1;
                }
            }
        }

        return 1;
    }
}