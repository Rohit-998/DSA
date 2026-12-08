package Trees;

import java.util.Stack;

import javax.swing.tree.TreeNode;

public class iterPostOrderUsingOneStack {
    // T=O(2N) , S=O(N)
    public static void print(TreeNode root) {

        TreeNode curr = root;
        Stack<TreeNode> st = new Stack<>();

        while (!st.isEmpty() || curr != null) {

            if (curr != null) {
                st.push(curr);
                curr = curr.left;
            } else {

                TreeNode temp = st.peek().right;
                if (temp == null) {
                    temp = st.pop();
                    System.out.println(temp.val);
                    while (!st.isEmpty() && temp == st.peek().right) {
                        temp = st.pop();
                        System.out.println(temp.val);
                    }
                } else {
                    curr = temp;
                }

            }

        }

    }
}
