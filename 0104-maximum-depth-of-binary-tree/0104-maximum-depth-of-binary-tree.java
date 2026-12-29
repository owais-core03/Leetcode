
class Solution {
    public int maxDepth(TreeNode root) {

        // Base case: Empty tree
        if (root == null) {
            return 0;
        }

        // Find left and right subtree depth
        int left = maxDepth(root.left);
        int right = maxDepth(root.right);

        // Return maximum depth + current node
        return 1 + Math.max(left, right);
    }
}
