class Solution {

    int max = 0;

    public int maxDepth(TreeNode root) {

        if(root == null) {
            return 0;
        }

        int left = maxDepth(root.left);
        int right = maxDepth(root.right);

        return 1 + Math.max(left, right);
    }

    void pre(TreeNode root) {

        if(root == null) {
            return;
        }

        int left = maxDepth(root.left);
        int right = maxDepth(root.right);

        if(left + right > max) {
            max = left + right;
        }

        pre(root.left);
        pre(root.right);
    }

    public int diameterOfBinaryTree(TreeNode root) {

        pre(root);

        return max;
    }
}