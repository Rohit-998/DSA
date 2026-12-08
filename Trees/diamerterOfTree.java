package Trees;

import javax.swing.tree.TreeNode;

public class diamerterOfTree {
    // Optimal T=O(N) , S=O(N)
    public static int length(TreeNode root, int[] dia) {
        if (root == null)
            return 0;

        int lh = length(root.left, dia);
        int rh = length(root.right, dia);
        dia[0] = Math.max(lh + rh, dia[0]);
        return 1 + Math.max(lh, rh);

    }

    public int diameterOfBinaryTree(TreeNode root) {
        int[] dia = new int[1];
        length(root, dia);
        return dia[0];

    }
}
