class Solution {
    public int[] sortEvenOdd(int[] nums) {
        int[] evenCount = new int[101];
        int[] oddCount = new int[101];

        for (int i = 0; i < nums.length; i++) {
            if (i % 2 == 0) evenCount[nums[i]]++;
            else oddCount[nums[i]]++;
        }

        // Fill even indices ascending (1 -> 100)
        int idx = 0;
        for (int val = 1; val <= 100; val++) {
            while (evenCount[val]-- > 0) {
                nums[idx] = val;
                idx += 2;
            }
        }

        // Fill odd indices descending (100 -> 1)
        idx = 1;
        for (int val = 100; val >= 1; val--) {
            while (oddCount[val]-- > 0) {
                nums[idx] = val;
                idx += 2;
            }
        }

        return nums;
    }
}