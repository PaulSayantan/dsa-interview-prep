class Solution {
    public int[] findErrorNums(int[] nums) {
        int[] answer = new int[2];
        Map<Integer, Integer> numsFreq = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if (numsFreq.getOrDefault(nums[i], 0) == 1) {
                answer[0] = nums[i];
            }
            numsFreq.put(nums[i], numsFreq.getOrDefault(nums[i], 0) + 1);
        }

        for (int i = 1; i <= nums.length; i++) {
            if (!numsFreq.containsKey(i)) {
                answer[1] = i;
            }
        }

        return answer;
    }
}