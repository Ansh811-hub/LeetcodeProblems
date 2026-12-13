
class Solution {
    public void recoverTree(TreeNode root) {

        List<TreeNode> nodes = new ArrayList<>();
        List<Integer> values = new ArrayList<>();

        inorder(root, nodes);

        // Store values
        for (TreeNode node : nodes) {
            values.add(node.val);
        }

        // Sort values
        Collections.sort(values);

        // Restore original nodes
        for (int i = 0; i < nodes.size(); i++) {
            nodes.get(i).val = values.get(i);
        }
    }

    void inorder(TreeNode root, List<TreeNode> nodes) {

        if (root == null) return;

        inorder(root.left, nodes);
        nodes.add(root);
        inorder(root.right, nodes);
    }
}
