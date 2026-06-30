package leetcode;

/**
 * @author 韩伟庆
 * @data 2026/6/18
 */
//class ListNode {
//    int val;
//    ListNode next;
//
//    ListNode(int x) {
//        val = x;
//    }
//}
public class deleteNode237 {

/*
https://leetcode.cn/problems/delete-node-in-a-linked-list/submissions/731605002/
*   head = [4,5,1,9], node = 5
    输出：[4,1,9]
* */
    class Solution {
        public void deleteNode(ListNode node) {
           node.val= node.next.val;
           node.next=node.next.next;
        }
    }
}
