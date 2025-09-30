package test.problems;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import src.problems.Problem002;
import src.utils.ListNode;

public class Problem002UnitTests {

	@Test
	public void testAddTwoNumbers_basic() {
		ListNode l1 = new ListNode(2, new ListNode(4, new ListNode(3)));
		ListNode l2 = new ListNode(5, new ListNode(6, new ListNode(4)));
		ListNode result = Problem002.addTwoNumbers(l1, l2);
		assertEquals(7, result.val);
		assertEquals(0, result.next.val);
		assertEquals(8, result.next.next.val);
		assertNull(result.next.next.next);
	}

	@Test
	public void testAddTwoNumbers_carryOver() {
		ListNode l1 = new ListNode(9, new ListNode(9, new ListNode(9)));
		ListNode l2 = new ListNode(1);
		ListNode result = Problem002.addTwoNumbers(l1, l2);
		assertEquals(0, result.val);
		assertEquals(0, result.next.val);
		assertEquals(0, result.next.next.val);
		assertEquals(1, result.next.next.next.val);
		assertNull(result.next.next.next.next);
	}

	@Test
	public void testAddTwoNumbers_differentLengths() {
		ListNode l1 = new ListNode(2, new ListNode(4));
		ListNode l2 = new ListNode(5, new ListNode(6, new ListNode(4)));
		ListNode result = Problem002.addTwoNumbers(l1, l2);
		assertEquals(7, result.val);
		assertEquals(0, result.next.val);
		assertEquals(5, result.next.next.val);
		assertNull(result.next.next.next);
	}

	@Test
	public void testCreateLinkedList() {
		Problem002 p = new Problem002();
		ListNode head = p.createLinkedList(342);
		assertEquals(2, head.val);
		assertEquals(4, head.next.val);
		assertEquals(3, head.next.next.val);
		assertNull(head.next.next.next);
	}

	@Test
	public void testCreateLinkedList_zero() {
		Problem002 p = new Problem002();
		ListNode head = p.createLinkedList(0);
		assertEquals(0, head.val);
		assertNull(head.next);
	}

	@Test
	public void testAddReversedList() {
		Problem002 p = new Problem002();
		ListNode head = new ListNode(2, new ListNode(4, new ListNode(3)));
		int value = p.addReversedList(head);
		assertEquals(342, value);
	}

	@Test
	public void testAddReversedList_zero() {
		Problem002 p = new Problem002();
		ListNode head = new ListNode(0);
		int value = p.addReversedList(head);
		assertEquals(0, value);
	}
}
