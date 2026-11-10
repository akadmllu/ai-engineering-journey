public class MiddleNode {
    static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    public static ListNode middleNode(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;
    }

    // Helper method to create a linked list
    public static ListNode createList(int[] values) {
        if (values == null || values.length == 0) {
            return null;
        }

        ListNode head = new ListNode(values[0]);
        ListNode current = head;

        for (int i = 1; i < values.length; i++) {
            current.next = new ListNode(values[i]);
            current = current.next;
        }

        return head;
    }

    // Helper method to print a linked list
    public static void printList(ListNode head) {
        ListNode current = head;

        while (current != null) {
            System.out.print(current.val + " -> ");
            current = current.next;
        }

        System.out.println("null");
    }

    public static void main(String[] args) {

        // Test Case 1: Odd number of nodes
        int[] test1 = {1, 2, 3, 4, 5};

        // Test Case 2: Even number of nodes
        int[] test2 = {1, 2, 3, 4, 5, 6};

        // Test Case 3: Single node
        int[] test3 = {10};

        ListNode head = createList(test1);

        System.out.print("Original List: ");
        printList(head);

        ListNode middle = middleNode(head);

        System.out.println("Middle Node: " +
                (middle != null ? middle.val : "null")); 
    }
}
