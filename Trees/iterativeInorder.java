package Trees;

import java.util.Stack;

import javax.swing.tree.TreeNode;

public class iterativeInorder {
    // T=O(N) , S=O(N)
    public static void print(TreeNode root) {
        if (root == null)
            return;

        Stack<TreeNode> st = new Stack<>();
        TreeNode node = root;
        while (true) {

            if (node != null) {
                st.push(node);
                node = node.left;
            } else {
                if (st.isEmpty()) {
                    break;
                }
                node = st.pop();
                System.out.println(node.val);
                node = node.right;
            }

        }

    }
}
