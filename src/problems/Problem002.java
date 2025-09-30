package src.problems;

import src.utils.ListNode;

/**
 * Problem 002 - Add Two Numbers
 * You are given two non-empty linked lists representing two non-negative integers. The digits are stored in reverse order,
 * and each of their nodes contains a single digit. Add the two numbers and return the sum as a linked list.
 * You may assume the two numbers do not contain any leading zero, except the number 0 itself.
 * 
 * Example:
 * Input: l1 = [2,4,3], l2 = [5,6,4]
 * Output: [7,0,8]
 * Explanation: 342 + 465 = 807.
 * 
 * Constraints:
 * The number of nodes in each linked list is in the range [1, 100].
 * 0 <= Node.val <= 9
 * It is guaranteed that the list represents a number that does not have leading zeros.
 */
public class Problem002 {
    
    public static void run() {
        System.out.println("Problem 002 - Add Two Numbers");
        ListNode l1 = new ListNode(2, new ListNode(4, new ListNode(3)));
        ListNode l2 = new ListNode(5, new ListNode(6, new ListNode(4)));
        // Expected output: [7,0,8]
        ListNode result = addTwoNumbers(l1, l2);
        System.out.println("Result: " + result.val + " -> " + result.next.val + " -> " + result.next.next.val);
    }

    /**
     * Adds two numbers represented by reversed singly linked lists.
     * <p>
     * Each input list represents a non-negative integer, where each node contains a single digit.
     * The digits are stored in reverse order, meaning the ones place is at the head of the list.
     * The function returns a new linked list representing the sum of the two numbers, also in reversed order.
     * <p>
     * For example, given l1 = [2,4,3] and l2 = [5,6,4], which represent 342 and 465 respectively,
     * the returned list will be [7,0,8], representing 807.
     *
     * @param l1 the head of the first linked list
     * @param l2 the head of the second linked list
     * @return the head of the linked list representing the sum of the two numbers
     */
    public static ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode dummyHead = new ListNode(0);
        ListNode current = dummyHead;
        int carry = 0;

        while (l1 != null || l2 != null || carry != 0) {
            int sum = carry;

            if (l1 != null) {
                sum += l1.val;
                l1 = l1.next;
            }

            if (l2 != null) {
                sum += l2.val;
                l2 = l2.next;
            }

            carry = sum / 10;
            current.next = new ListNode(sum % 10);
            current = current.next;
        }

        return dummyHead.next;
    }

    /**
     * Creates a reversed singly linked list from an integer.
     * <p>
     * Each digit of the integer is stored in a node, with the least significant digit (ones place)
     * at the head of the list, followed by the next higher place values (tens, hundreds, etc.).
     * <p>
     * For example, given the integer 342, the method returns a list 2 -> 4 -> 3.
     *
     * @param number the integer to convert into a reversed linked list
     * @return the head of the singly linked list representing the reversed digits of the integer
     */
    public ListNode createLinkedList(int number) {
        if (number == 0) {
            return new ListNode(0);
        }

        ListNode head = null;
        ListNode current = null;

        while (number > 0) {
            int digit = number % 10;
            ListNode newNode = new ListNode(digit);

            if (head == null) {
                head = newNode;
                current = head;
            } else {
                current.next = newNode;
                current = current.next;
            }

            number /= 10;
        }

        return head;
    }

    /**
     * Calculates the integer value represented by a reversed singly linked list.
     * <p>
     * Each node in the list contains a single digit. The head of the list represents
     * the least significant digit (ones place), and each subsequent node represents
     * the next higher place value (tens, hundreds, etc.).
     * <p>
     * For example, given a list 2 -> 4 -> 3, the method returns 342.
     *
     * @param node the head of the singly linked list where each node contains a digit
     * @return the integer value represented by the reversed linked list
     */
    public int addReversedList(ListNode node) {
        int sum = 0;
        int multiplier = 1;
        
        while (node != null) {
            sum += node.val * multiplier;
            multiplier *= 10;
            node = node.next;
        }

        return sum;
    }
}
