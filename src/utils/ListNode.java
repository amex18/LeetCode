package src.utils;

/**
 * Helper class for singly-linked list.
 * Defined to help with Problem 002 - Add Two Numbers.
 * @see src.problems.Problem002
 */
public class ListNode {
    public int val;
    public ListNode next;

    public ListNode() {}

    public ListNode(int val) { 
        this.val = val;
    }

    public ListNode(int val, ListNode next) { 
        this.val = val; this.next = next; 
    }
}
