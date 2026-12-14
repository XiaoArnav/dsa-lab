import java.util.*;

public class qus02 {
    static class Node {
        int value;
        Node next, prev;
    }

    static Node head, tail;

    static void addFirst(int value) {
        Node nN = new Node();
        nN.value = value;

        if (head == null) {
            head = nN;
            tail = nN;
        } else {
            nN.next = head;
            head.prev = nN;
            head = nN;
        }
    }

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

    public static void main(String[] args) {
        addLast(20);
        addLast(30);
        addLast(40);

        addFirst(10);
        addLast(50);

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
