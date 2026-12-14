import java.util.*;

public class qus03 {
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

    static void insertAfter(int pos, int value) {
        Node curr = head;
        for (int i = 0; i < pos && curr != null; i++) {
            curr = curr.next;
        }
        if (curr == null) {
            return;
        }

        Node nN = new Node();
        nN.value = value;
        nN.prev = curr;
        nN.next = curr.next;

        if (curr.next != null) {
            curr.next.prev = nN;
        } else {
            tail = nN;
        }
        curr.next = nN;
    }

    public static void main(String[] args) {
        addLast(10);
        addLast(20);
        addLast(40);
        addLast(50);
        insertAfter(1, 30);

        for (Node curr = head; curr != null; curr = curr.next) {
            System.out.print(curr.value + " ");
        }
        System.out.println();

        for (Node curr = tail; curr != null; curr = curr.prev) {
            System.out.print(curr.value + " ");
        }
        System.out.println();
    }
}
