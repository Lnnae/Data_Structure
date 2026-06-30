package leetcode;

import javax.swing.tree.TreeNode;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/**
 * @author 韩伟庆
 * @data 2026/6/24
 */

public class postorderTraversal145 {
    class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode() {
        }

        TreeNode(int val) {
            this.val = val;
        }

        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    //给你一棵二叉树的根节点 root ，返回其节点值的 后序遍历
    //递归
    public List<Integer> postorderTraversal(TreeNode root) {
            ArrayList<Integer> cur = new ArrayList<>();
        def(cur,root);
        return cur;
    }
    public void def(ArrayList cur, TreeNode dir){
        if (dir == null)return;
        def(cur, dir.left);
        def(cur,dir.right);
        cur.add(dir.val);
    }

    //迭代的方法，不用递归

}
