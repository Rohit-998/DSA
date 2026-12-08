package Trees;

import java.util.Stack;

import javax.swing.tree.TreeNode;

public class iterativePostorder {

    // T=O(N) , S=O(2N)
    public static void print(TreeNode root) {

        if (root == null)
            return;

        Stack<TreeNode> st1 = new Stack<>();
        Stack<TreeNode> st2 = new Stack<>();

        st1.push(root);

        while (!st1.isEmpty()) {

            TreeNode currNode = st1.pop();
            if (currNode.left != null) {
                st1.add(currNode.left);
            }
            if (currNode.right != null) {
                st1.add(currNode.right);
            }
            st2.push(currNode);

        }
        while (!st2.isEmpty()) {
            System.out.println(st2.pop().val);

        }

    }

}
