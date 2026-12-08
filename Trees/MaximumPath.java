package Trees;

import javax.swing.tree.TreeNode;

public class MaximumPath {
    // Optimal T=O(N) , S=O(N)
    public static int maxPath(TreeNode root, int[] p) {
        if (root == null) {
            return 0;
        }

        int lSum = Math.max(0, maxPath(root.left, p));
        int rSum = Math.max(0, maxPath(root.right, p));

        p[0] = Math.max(p[0], lSum + rSum + root.val);

        return (root.val + Math.max(lSum, rSum));
    }

    public int maxPathSum(TreeNode root) {
        int[] p = new int[1];
        p[0] = Integer.MIN_VALUE;
        maxPath(root, p);
        return p[0];
    }
}
