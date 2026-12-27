/**
 * Stack.java
 *
 * Your Name:        Emir Böke
 * Your Student ID:  240446601
 * Your Date:        24.11.2026
 */

public class Stack {

    private Node top;

    public Stack() {
        top = null;
    }

    // STEP 1: push() - O(1)
    public void push(String value) {
        Node newNode = new Node(value);
        newNode.next = top;
        top = newNode;
    }

    // STEP 2: pop() - O(1)
    public String pop() {
        if (isEmpty()) {
            return null;
        }
        String value = top.data;
        top = top.next;
        return value;
    }

    // STEP 3: peek() - O(1)
    public String peek() {
        if (isEmpty()) {
            return null;
        }
        return top.data;
    }

    // STEP 4: isEmpty() - O(1)
    public boolean isEmpty() {
        return top == null;
    }

    public void display() {

        if (isEmpty()) {
            System.out.println("Empty");
            return;
        }

        Node current = top;

        while (current != null) {

            System.out.print(current.data);

            if (current.next != null) {
                System.out.print(" -> ");
            }

            current = current.next;
        }

        System.out.println();
    }
}
