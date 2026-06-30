package leetcode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Stack;

/**
 * @author 韩伟庆
 * @data 2026/6/24
 */
public class preorderTraversal144 {
     public class TreeNode {
      int val;
      TreeNode left;
      TreeNode right;
      TreeNode() {}
      TreeNode(int val) { this.val = val; }
      TreeNode(int val, TreeNode left, TreeNode right) {
          this.val = val;
          this.left = left;
          this.right = right;
      }
  }

    public List<Integer> preorderTraversal(TreeNode root) {
        ArrayList<Integer> integers = new ArrayList<>();

        def(integers,root);
        return integers;
    }
    public void def(ArrayList cur, TreeNode dir){
         if (dir == null)return;

        cur. add(dir.val);
        def(cur, dir.left);
        def(cur, dir.right);

    }

    //迭代
    public List preoder(TreeNode node){
        List<Integer> integers = new ArrayList<>();
        if (node != null){
             Stack<TreeNode> stack = new Stack<>();
             stack.push(node);
             integers.add(node.val);
             while (!stack.isEmpty()){
                 node = stack.pop();
                 if (node.right != null){
                     stack.push(node.right);    //压栈
                 }
                 if (node.left != null){
                     stack.push(node.left);
                 }
             }
         }
        return integers;
    }
}
