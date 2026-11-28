class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int maxlen = 0, count = 0;
        int curr = 0;
        while (curr < nums.length) {
            if (nums[curr] == 1) {
                count++;
            } else {
                maxlen = Math.max(maxlen, count);
                count = 0;
            }
            maxlen = Math.max(maxlen, count);
            curr++;
        }
        return maxlen;
    }
}