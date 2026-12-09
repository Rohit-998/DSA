package Trees;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

import javax.swing.tree.TreeNode;

public class zigZagTreversal {
    // Optimal T=O(N) , S=O(N)
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        boolean flag = true;

        Queue<TreeNode> q = new LinkedList<>();
        List<List<Integer>> list = new ArrayList<>();
        if (root == null) {
            return list;
        }

        q.add(root);

        while (!q.isEmpty()) {

            int lvlNum = q.size();
            List<Integer> sublist = new ArrayList<>();
            for (int i = 0; i < lvlNum; i++) {
                if (q.peek().right != null) {
                    q.add(q.peek().right);
                }
                if (q.peek().left != null) {
                    q.add(q.peek().left);
                }
                sublist.add(q.poll().val);

            }
            if (!flag) {
                list.add(sublist);
                flag = true;
            } else {
                Collections.reverse(sublist);
                list.add(sublist);
                flag = false;
            }

        }

        return list;

    }
}
