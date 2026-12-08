package Trees;

import java.util.Stack;

import javax.swing.tree.TreeNode;

public class iterativePreorder {

    // T=O(N) , S=O(N)
    public static void print(TreeNode root) {
        if (root == null)
            return;

        Stack<TreeNode> st = new Stack<>();
        st.push(root);

        while (!st.isEmpty()) {
            TreeNode curr = st.pop();
            System.out.println(curr.val);

            if (curr.right != null) {
                st.push(curr.right);
            }
            if (curr.left != null) {
                st.push(curr.left);
            }
        }
    }

}
