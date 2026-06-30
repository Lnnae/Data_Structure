package leetcode;

/**
 * @author 韩伟庆
 * @data 2026/6/18
 */
public class TwoSum {

     static class ListNode {
        int val;
        ListNode next;

        ListNode() {
        }

        ListNode(int val) {
            this.val = val;
        }

        ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }
    }

    /*
l1 = [2,4,3], l2 = [5,6,4]
输出：[7,0,8]
解释：342 + 465 = 807.
    * */
   static class Solution {
        public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
            // 1. 创建一个虚拟头节点，最后返回 dummy.next 即可
            ListNode dummy = new ListNode(0);
            ListNode tail = dummy;
            int carry = 0;

                /*
            l1 = [2,4,3], l2 = [5,6,4]
            输出：[7,0,8]
            解释：342 + 465 = 807.
                * */
            /*
            *   判断是否为空，并且把n1,n2都    加给sum
            *   1.首先n1和n2先执行完后三目运算后，sum进行累加
            *       sum=2+5，carry = 0， tail.next=7 ==> tail= 7
            *       sum=4+6, carry=1, tail.next=0 ==>         0
            *       sum=3+4+1, carry=0, tail.next=8 ==>       8
            *
            **/
            while (l1 != null || l2 != null) {
                int n1 = l1 != null ? l1.val : 0;
                int n2 = l2 != null ? l2.val : 0;
                int sum = n1 + n2 + carry;
                carry = sum / 10;
                // 直接接在 tail 后面，不需要判断是不是第一次
                tail.next = new ListNode(sum % 10);
                tail = tail.next;

                if (l1 != null) l1 = l1.next;
                if (l2 != null) l2 = l2.next;
            }

            // 2. 循环结束后，检查最后一位是否有进位
            if (carry > 0) {
                tail.next = new ListNode(carry);
            }

            return dummy.next;
        }


    }
    public static void main(String[] args) {
        ListNode n1 = new ListNode(4, new ListNode(3));
        ListNode n2 = new ListNode(6, new ListNode(4));

        ListNode listNode1 = new ListNode(2, n1);

        ListNode listNode2 = new ListNode(5, n2);
    }
}
