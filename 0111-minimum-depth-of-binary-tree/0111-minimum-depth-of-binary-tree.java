class Solution {
    public int minDepth(TreeNode root) {

int ans = 0;

        if (root == null) {
            return 0;
        }

        int left = minDepth(root.left);
        int right = minDepth(root.right);

        if(Math.min(left, right) + 1 == 1){
            return Math.max(left,right) + 1;
        }
        return 1 + Math.min(left, right);
    }
}