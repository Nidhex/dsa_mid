

class Node {
    int val;
    Node next;

    Node(int val) {
        this.val = val;
        this.next = null;
    }
}

public class link {

    public static void displayrec(Node head) {
        if (head == null) return;

        displayrec(head.next);
        System.out.print(head.val + " ");
    }

    public static void display(Node head) {
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.val + " ");
            temp = temp.next;
        }

        System.out.println();
    }

    // get value at index
    private static int get(Node head, int idx) {
        Node temp = head;

        for (int i = 0; i < idx; i++) {
            temp = temp.next;
        }

        return temp.val;
    }

    public static void main(String[] args) {

        Node a = new Node(10);
        Node b = new Node(20);
        Node c = new Node(30);
        Node d = new Node(40);
        Node e = new Node(50);

        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;

        display(a);              // 10 20 30 40 50
        displayrec(a);           // 50 40 30 20 10
        System.out.println();

        System.out.println(get(a, 2)); // 30
    }
}