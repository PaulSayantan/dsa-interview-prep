class Solution {
    public int[] shuffle(int[] nums, int n) {
        int[] answer = new int[n * 2];
        int i = 0, k = 0;
        for (int j = n; j < (n * 2); j++) {
            answer[k] = nums[i];
            answer[k + 1] = nums[j];
            i++;
            k += 2;
        }
        return answer;
    }
}