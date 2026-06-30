package leetcode.map;

/**
 * @author 韩伟庆
 * @data 2026/6/18
 */


//LCR023.相交链表
public class singly_linked_list023 {
    //哈希表集合
    public class Solution {
//        public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
//            Set<ListNode> visited = new HashSet<ListNode>();
//            ListNode temp = headA;
//            while (temp != null) {
//                visited.add(temp);
//                temp = temp.next;
//            }
//            temp = headB;
//            while (temp != null) {
//                if (visited.contains(temp)) {
//                    return temp;
//                }
//                temp = temp.next;
//            }
//            return null;
//        }

        public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
            if (headA == null || headB == null) {
                return null;
            }
            ListNode pA = headA, pB = headB;
            while (pA != pB) {
                pA = pA == null ? headB : pA.next;
                pB = pB == null ? headA : pB.next;
            }
            return pA;
        }
    }
}
class ListNode {
    int val;
    ListNode next;

    ListNode(int x) {
        val = x;
        next = null;
    }
}