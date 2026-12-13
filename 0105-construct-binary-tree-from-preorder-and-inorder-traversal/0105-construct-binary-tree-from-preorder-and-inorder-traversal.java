
class Solution {

    public TreeNode buildTree(int[] preorder, int[] inorder) {

        if (preorder.length == 0) {
            return null;
        }

        // First preorder element is root
        TreeNode root = new TreeNode(preorder[0]);

        // Find root in inorder
        int mid = 0;

        for (int i = 0; i < inorder.length; i++) {
            if (inorder[i] == root.val) {
                mid = i;
                break;
            }
        }

        // Create left arrays
        int[] leftPre = Arrays.copyOfRange(
            preorder, 1, mid + 1
        );

        int[] leftIn = Arrays.copyOfRange(
            inorder, 0, mid
        );

        // Create right arrays
        int[] rightPre = Arrays.copyOfRange(
            preorder, mid + 1, preorder.length
        );

        int[] rightIn = Arrays.copyOfRange(
            inorder, mid + 1, inorder.length
        );

        // Recursively build subtrees
        root.left = buildTree(leftPre, leftIn);
        root.right = buildTree(rightPre, rightIn);

        return root;
    }
}
