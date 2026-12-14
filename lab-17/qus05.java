import java.util.*;

public class qus05 {
    static class Node {
        int value;
        Node next, prev;
    }

    static Node head, tail;

    static void aL(int value) {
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

    static void reverse() {
        Node curr = head;
        Node temp = null;
        while (curr != null) {
            temp = curr.prev;
            curr.prev = curr.next;
            curr.next = temp;
            curr = curr.prev;
        }
        if (temp != null) {
            tail = head;
            head = temp.prev;
        }
    }

    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            aL(i);
        }
        reverse();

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