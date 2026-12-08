package Trees;

import javax.swing.tree.TreeNode;

public class checkBalancedTree {
    public static int length(TreeNode root) {
        if (root == null)
            return 0;

        int lh = length(root.left);
        int rh = length(root.right);

        return 1 + Math.max(lh, rh);

    }

    public boolean isBalanced(TreeNode root) {
        if (root == null)
            return true;

        int lh = length(root.left);
        int rh = length(root.right);

        if (Math.abs(lh - rh) > 1) {
            return false;
        }

        boolean left = isBalanced(root.left);
        boolean right = isBalanced(root.right);

        if (!left || !right)
            return false;

        return true;
    }
}
