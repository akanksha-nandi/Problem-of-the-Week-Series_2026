/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Level1_InsertGreatestCommonDivisorsInLinkedList {
    public ListNode insertGreatestCommonDivisors(ListNode head) {
        ListNode curr = head;

        while (curr.next != null) {
            curr.next = new ListNode(gcd(curr.val, curr.next.val), curr.next);
            curr = curr.next.next;
        }

        return head;
    }

    public int gcd(int a, int b) {
        int min = Math.min(a, b);
        int max = Math.max(a, b);

        for (int i = min; i > 0; i--) if (max % i == 0 && min % i == 0) return i;

        return 1;
    }
}
