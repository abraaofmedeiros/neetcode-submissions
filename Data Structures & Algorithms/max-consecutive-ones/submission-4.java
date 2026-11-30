class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int max = 0;
        int counter = 0;

        for(int num : nums) {
            if(num == 1) {
                counter += 1;

                if(counter > max) {
                    max = counter;
                }
            } else {
                counter = 0;
            }
        }

        return max;
    }
}