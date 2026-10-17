package org.java_tutorials.tuition.shahir.class12;

public class LinkedList {
    Node head;
    Node tail;

    public LinkedList() {
        head = null;
        tail = null;
    }

    public void insert(int data) {
        if (head == null) {
            head = new Node(data, null);
            tail = head;
        } else {
            tail.next = new Node(data, null);
            tail = tail.next;
        }
    }

    public void printList() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }

    static void main() {
        LinkedList list = new LinkedList();
        for (int i = 0; i <= 10; i++) {
            list.insert(i);
        }
       list.printList();
    }
}
