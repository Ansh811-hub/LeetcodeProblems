class Solution {
    public TreeNode increasingBST(TreeNode root) {
        List<Integer> list = new ArrayList<>();
        inorder(root, list);

        TreeNode dummy = new TreeNode(0);
        TreeNode curr = dummy;

        for (int val : list) {
            curr.right = new TreeNode(val);
            curr = curr.right;
        }

        return dummy.right;
    }

    private void inorder(TreeNode root, List<Integer> list) {
        if (root == null) return;
        
        inorder(root.left, list);
        list.add(root.val);
        inorder(root.right, list);
    }
}