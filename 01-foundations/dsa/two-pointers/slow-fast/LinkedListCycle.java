public class LinkedListCycle {

    static class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
        }
    }

    // Implement your solution here
    public static boolean hasCycle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            
            if (slow == fast) {
                return true;
            }
        }
        
        return false;
    }

    // Create a normal linked list
    public static ListNode createList(int[] values) {
        if (values == null || values.length == 0) {
            return null;
        }

        ListNode head = new ListNode(values[0]);
        ListNode current = head;

        int i = 1;
        while (i < values.length) {
            current.next = new ListNode(values[i]);
            current = current.next;
            i++;
        }

        return head;
    }

    // Create a cycle by connecting the tail to the node at position pos.
    // Position is zero-based. pos = -1 means no cycle.
    public static ListNode createCycleList(int[] values, int pos) {
        ListNode head = createList(values);

        if (head == null || pos < 0) {
            return head;
        }

        ListNode current = head;
        ListNode cycleNode = null;
        int index = 0;

        while (current.next != null) {
            if (index == pos) {
                cycleNode = current;
            }
            current = current.next;
            index++;
        }

        if (index == pos) {
            cycleNode = current;
        }

        if (cycleNode != null) {
            current.next = cycleNode;
        }

        return head;
    }

    public static void main(String[] args) {

        // Test 1: No cycle
        ListNode test1 = createCycleList(
                new int[]{1, 2, 3, 4, 5}, -1);

        // Test 2: Cycle from tail to node at index 1
        ListNode test2 = createCycleList(
                new int[]{1, 2, 3, 4, 5}, 1);

        // Test 3: Cycle between nodes 4 and 5
        ListNode test3 = createCycleList(
                new int[]{1, 2, 3, 4, 5}, 3);

        // Test 4: Empty list
        ListNode test4 = null;

        System.out.println("Test 1: " + hasCycle(test1));
        System.out.println("Test 2: " + hasCycle(test2));
        System.out.println("Test 3: " + hasCycle(test3));
        System.out.println("Test 4: " + hasCycle(test4));
    }
}