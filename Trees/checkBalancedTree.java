package Trees;

import javax.swing.tree.TreeNode;

public class checkBalancedTree {
    // Brute T=O(N^2) , S=O(N)
    public static int length(TreeNode root) {
        if (root == null)
            return 0;

        int lh = length(root.left);
        int rh = length(root.right);

        return 1 + Math.max(lh, rh);

    }

    // public boolean isBalanced(TreeNode root) {
    // if (root == null)
    // return true;

    // int lh = length(root.left);
    // int rh = length(root.right);

    // if (Math.abs(lh - rh) > 1) {
    // return false;
    // }

    // boolean left = isBalanced(root.left);
    // boolean right = isBalanced(root.right);

    // if (!left || !right)
    // return false;

    // return true;
    // }

    // Optimal T=O(N) , S=O(N)
    public static int length2(TreeNode root) {
        if (root == null)
            return 0;

        int lh = length2(root.left);
        if (lh == -1) return -1;
        int rh = length2(root.right);
        if (rh == -1) return -1;
        if (Math.abs(lh - rh) > 1)
            return -1;

        return 1 + Math.max(lh, rh);

    }

    public boolean isBalanced(TreeNode root) {

        if (length2(root) == -1) {
            return false;
        }

        return true;

    }

}
