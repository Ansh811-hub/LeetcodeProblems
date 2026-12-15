class Solution {
    private int i = 0;

    public TreeNode bstFromPreorder(int[] preorder) {
        return build(preorder, Integer.MAX_VALUE);
    }

    private TreeNode build(int[] preorder, int bound) {
        // Base case: all elements used OR current value belongs to a parent's right subtree
        if (i == preorder.length || preorder[i] > bound) {
            return null;
        }

        TreeNode root = new TreeNode(preorder[i++]);
        
        // Left subtree values must be strictly less than root.val
        root.left = build(preorder, root.val);
        
        // Right subtree values must be less than the inherited upper bound
        root.right = build(preorder, bound);

        return root;
    }
}