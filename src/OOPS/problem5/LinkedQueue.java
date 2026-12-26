package OOPS.problem5;

public class LinkedQueue<T> {

    // Node of the linked list
    private static class Node<T> {

        T data;
        Node<T> next;

        Node(T data) {

            this.data = data;
            this.next = null;
        }
    }

    private Node<T> front;
    private Node<T> rear;
    private int size;

    // Add an element to the rear of the queue
    public void enqueue(T data) {

        Node<T> newNode = new Node<>(data);

        if (rear == null) {

            front = newNode;
            rear = newNode;

        } else {

            rear.next = newNode;
            rear = newNode;
        }

        size++;
    }

    // Remove an element from the front of the queue
    public T dequeue() {

        if (isEmpty()) {

            return null;
        }

        T data = front.data;

        front = front.next;

        if (front == null) {

            rear = null;
        }

        size--;

        return data;
    }

    // Retrieve front element without removing it
    public T peek() {

        if (isEmpty()) {

            return null;
        }

        return front.data;
    }

    // Check whether queue is empty
    public boolean isEmpty() {

        return front == null;
    }

    // Retrieve number of elements
    public int size() {

        return size;
    }

    // Display all queue elements without removing them
    public void display() {

        Node<T> current = front;

        while (current != null) {

            System.out.println(current.data);

            current = current.next;
        }
    }
}