class Solution {
    public int[] getConcatenation(int[] nums) {
        int n = nums.length;
        int[] answer = new int[2 * n];
        int i = 0;
        int j = n - 1;

        while (i <= j) {
            answer[i] = nums[i];
            answer[i + n] = nums[i];
            i++;
            
            if (i != j) {
                answer[j] = nums[j];
                answer[j + n] = nums[j];
                j--;
            }
            
        }

        return answer;
    }
}