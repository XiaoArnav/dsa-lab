import java.util.*;

public class qus09 {
    static class Node {
        int value;
        Node next, prev;
    }

    static Node head, tail;

    static void addLast(int value) {
        Node nN = new Node();
        nN.value = value;
        if (head == null) {
            head = nN;
            tail = nN;
        } else {
            tail.next = nN;
            nN.prev = tail;
            tail = nN;
        }
    }

    static void findPairs(int target) {
        Node left = head;
        Node right = tail;
        boolean found = false;

        while (left != null && right != null && left != right && right.next != left) {
            int sum = left.value + right.value;
            if (sum == target) {
                System.out.println(left.value + " " + right.value);
                found = true;
                left = left.next;
                right = right.prev;
            } else if (sum < target) {
                left = left.next;
            } else {
                right = right.prev;
            }
        }

        if (!found) {
            System.out.println(-1);
        }
    }

    public static void main(String[] args) {
        addLast(1);
        addLast(2);
        addLast(4);
        addLast(5);
        addLast(6);
        addLast(8);
        addLast(9);
        findPairs(7);
    }
}