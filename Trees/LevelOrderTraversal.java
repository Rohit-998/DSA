package Trees;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

import javax.swing.tree.TreeNode;

public class LevelOrderTraversal {
    // T=O(N) , S=O(N)
    public List<List<Integer>> levelOrder(TreeNode root) {
        Queue<TreeNode> queue = new ArrayDeque<>();
        List<List<Integer>> list = new ArrayList<>();

        if (root == null) {
            return list;
        }
        queue.add(root);

        while (!queue.isEmpty()) {
            int lvlNum = queue.size();
            List<Integer> subList = new ArrayList<>();
            for (int i = 0; i < lvlNum; i++) {
                if (queue.peek().left != null) {
                    queue.add(queue.peek().left);
                }
                if (queue.peek().right != null) {
                    queue.add(queue.peek().right);
                }
                subList.add(queue.poll().val);
            }
            list.add(subList);
        }

        return list;
    }

}
