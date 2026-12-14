import java.util.*;

public class qus01 {
    static class Node {
        int value;
        Node next, prev;
    }

    public static void main(String[] args) {
        int n = 5;
        Node head = null, tail = null;

        for (int i = 1; i <= n; i++) {
            Node nN = new Node();
            nN.value = i;

            if (head == null) {
                head = tail = nN;
            } else {
                tail.next = nN;
                nN.prev = tail;
                tail = nN;
            }
        }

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
