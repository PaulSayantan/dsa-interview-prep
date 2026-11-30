class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        /*INTUITION:
           Since all numbers are in the range [1, n], we can use the array indices 
           [0, n-1] as a hash map. If a number 'x' exists, we mark the index 'x-1'.
           We use the sign of the element at that index as the marker:
            - Negative means the number (index + 1) has been seen.
            - Positive means the number (index + 1) is missing.
        */

        // STEP 1: Mark visited indices
        for (int i = 0; i < nums.length; i++) {
            // Get the absolute value because the number might have been marked negative already
            int num = Math.abs(nums[i]);

            // Calculate the corresponding index for this number (1-based to 0-based)
            int idx = num - 1;

            // If the value at this index is positive, mark that position as visited by making it negative
            if (nums[idx] > 0) {
                nums[idx] = -nums[idx];
            }
        }

        // STEP 2: Collect missing numbers
        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < nums.length; i++) {
            // If the value is still positive, it means the number (i + 1) was never encountered
            if (nums[i] > 0) {
                result.add(i + 1);
            }
        }

        return result;
    }
}

/*
SIMILAR PROBLEMS USING INDEX MARKING / CYCLE SORT PATTERN:

1. Find All Duplicates in an Array (LeetCode 442)
   - Instead of looking for positive indices at the end, you look for indices that were already marked negative when you encountered them.

2. First Missing Positive (LeetCode 41)
   - A harder variation where you first segregate positive numbers and then use index marking to find the smallest missing positive integer.

3. Set Mismatch (LeetCode 645)
   - Find both the duplicate number and the missing number using similar index manipulation or mathematical sums.

4. Find the Duplicate Number (LeetCode 287)
   - Can be solved using Floyd's Tortoise and Hare (Cycle Detection) on the array values treated as pointers, which is conceptually related to cycle sort.

5. Missing Number (LeetCode 268)
   - A simpler version where only one number is missing from [0, n]. Can be solved with XOR, Sum, or index marking.
*/