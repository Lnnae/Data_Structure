package leetcode;

/**
 * @author 韩伟庆
 * @data 2026/6/18
 */
 class ListNode {
    int val;
    ListNode next;
    ListNode() {}
    ListNode(int val) { this.val = val; }
    ListNode(int val, ListNode next) { this.val = val; this.next = next; }
}

class Solution {

    public ListNode reverseList(ListNode head) {

        ListNode pre = null;
        ListNode cur = head;

        while (cur != null) {

            ListNode next = cur.next;

            cur.next = pre;

            pre = cur;

            cur = next;
        }

        return pre;
    }
}
public class reverseList206 {
    public static void main(String[] args) {

        // 创建链表
        // 1 -> 2 -> 3 -> 4 -> 5

        ListNode n1 = new ListNode(1);
        ListNode n2 = new ListNode(2);
        ListNode n3 = new ListNode(3);
        ListNode n4 = new ListNode(4);
        ListNode n5 = new ListNode(5);

        n1.next = n2;
        n2.next = n3;
        n3.next = n4;
        n4.next = n5;

        Solution solution = new Solution();

        ListNode head = solution.reverseList(n1);

        // 打印结果
        while (head != null) {
            System.out.print(head.val + " ");
            head = head.next;
        }
    }

}
