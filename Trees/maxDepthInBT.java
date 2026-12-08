package Trees;

import javax.swing.tree.TreeNode;

public class maxDepthInBT {
    // T=O(N) , S=O(N)
    public int maxDepth(TreeNode root) {
        if (root == null)
            return 0;

        int lh = maxDepth(root.left);
        int rh = maxDepth(root.right);

        return 1 + Math.max(lh, rh);

    }
}
