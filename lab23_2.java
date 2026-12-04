package block5;

interface Queue<T> {
    void enqueue(T element);
    T dequeue();
    T element();
    int size();
    boolean isEmpty();
    void clear();
}

abstract class AbstractQueue<T> implements Queue<T> {
    protected int size = 0;
    public int size() {
        return size; }
    public boolean isEmpty() {
        return size == 0; }
    public void clear() {
        while (!isEmpty()) dequeue(); }
}

class LinkedQueue<T> extends AbstractQueue<T> {
    private class Node {
        T data;
        Node next;
        Node(T data) {
            this.data = data; }
    }
    private Node front, rear;

    @Override
    public void enqueue(T element) {
        Node newNode = new Node(element);
        if (isEmpty()) {
            front = rear = newNode; }
        else {
            rear.next = newNode;
            rear = newNode; }
        size++;
    }

    @Override
    public T dequeue() {
        if (isEmpty()) throw new RuntimeException("Очередь пуста");
        T data = front.data;
        front = front.next;
        if (front == null)
            rear = null;
        size--;
        return data;
    }

    @Override
    public T element() {
        if (isEmpty()) throw new RuntimeException("Очередь пуста");
        return front.data;
    }
}

public class lab23_2 {
}
