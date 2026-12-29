class Solution {
    public int scoreDifference(int[] nums) {

        int p1 = 0;
        int p2 = 0;
        boolean player1 = true;

        for (int i = 0; i < nums.length; i++) {

            if (nums[i] % 2 != 0) {
                player1 = !player1;
            }

            if (i % 6 == 5) {
                player1 = !player1;
            }

            if (player1) {
                p1 += nums[i];
            } else {
                p2 += nums[i];
            }
        }

        return p1 - p2;
    }
}