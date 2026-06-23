/**
 * Sequence: 5
 * Company: AMAZON
 * Part: A
 * Topic: LinkedList
 * Problem: Palindromic Linked List
 */
public class Q005_Palindromic_Linked_List {
    // Node class represents a single element of the linked list
    static class Node {
        int val;
        Node next;
    }

    static Node newNode(int key) {
        Node temp = new Node();
        temp.val = key;
        temp.next = null;
        return temp;
    }

    public static boolean isPalindrome(Node head) {
        // Use fast/slow pointers to find middle, reverse second half
        // then compare first half and reversed second half
        
        // Initialize fast pointer (moves 2 steps) and slow pointer (moves 1 step)
        Node fast = head;
        Node slow = head;

        // Find middle of linked list using fast and slow pointers
        while (slow != null && fast.next != null) {
            fast = fast.next.next; // fast moves 2 steps
            slow = slow.next;      // slow moves 1 step
        }
        
        // If fast is not null, it means odd length list, so move slow to next node
        if (fast != null) {
            slow = slow.next;
        }
        
        // Reverse the second half of the list starting from slow pointer
        slow = reverse(slow);
        
        // Reset fast pointer to head to compare first half with reversed second half
        fast = head;
        
        // Compare values of first half and reversed second half
        while (slow != null && fast != null) {
            // If values don't match, list is not a palindrome
            if (slow.val != fast.val) {
                return false;
            }
            fast = fast.next;
            slow = slow.next;
        }
        
        // If all values matched, list is a palindrome
        return true;
    }

    static Node reverse(Node head) {
        // Reverse linked list iteratively and return new head
        Node prev = null;
        while (head != null) {
            Node next = head.next;
            head.next = prev;
            prev = head;
            head = next;
        }
        return prev;
    }

    public static void main(String[] args) {
        // Example 1: palindrome list 1->2->3->2->1
        Node head1 = newNode(1);
        head1.next = newNode(2);
        head1.next.next = newNode(3);
        head1.next.next.next = newNode(2);
        head1.next.next.next.next = newNode(1);
        System.out.println(isPalindrome(head1)); // expected: true

        // Example 2: non-palindrome list 1->2->3
        Node head2 = newNode(1);
        head2.next = newNode(2);
        head2.next.next = newNode(3);
        System.out.println(isPalindrome(head2)); // expected: false
    }
}
