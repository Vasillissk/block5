package block5;

// 1. МОДУЛЬ (Все статическое)
class ArrayQueueModule {
    private static Object[] elements = new Object[5];
    private static int size = 0;
    private static int front = 0;

    public static void enqueue(Object element) {
        if (size == elements.length)
            expand();
        elements[(front + size) % elements.length] = element;
        size++;
    }
    public static Object element() {
        if (size == 0) throw new RuntimeException("Очередь пуста");
        return elements[front];
    }
    public static Object dequeue() {
        if (size == 0) throw new RuntimeException("Очередь пуста");
        Object el = elements[front];
        elements[front] = null;
        front = (front + 1) % elements.length;
        size--;
        return el;
    }
    public static int size() {
        return size; }
    public static boolean isEmpty() {
        return size == 0; }
    public static void clear() {
        elements = new Object[5];
        size = 0;
        front = 0;}
    private static void expand() {
        Object[] newElements = new Object[elements.length * 2];
        for (int i = 0; i < size; i++)
            newElements[i] = elements[(front + i) % elements.length];
        elements = newElements; front = 0;
    }
}

class ArrayQueueADT {
    private Object[] elements = new Object[5];
    private int size = 0;
    private int front = 0;

    public static void enqueue(ArrayQueueADT q, Object element) {
        if (q.size == q.elements.length)
            expand(q);
        q.elements[(q.front + q.size) % q.elements.length] = element;
        q.size++;
    }
    public static Object dequeue(ArrayQueueADT q) {
        if (q.size == 0) throw new RuntimeException("Очередь пуста");
        Object el = q.elements[q.front];
        q.front = (q.front + 1) % q.elements.length;
        q.size--;
        return el;
    }
    private static void expand(ArrayQueueADT q) {
        Object[] newElements = new Object[q.elements.length * 2];
        for (int i = 0; i < q.size; i++)
            newElements[i] = q.elements[(q.front + i) % q.elements.length];
        q.elements = newElements; q.front = 0;
    }
}

class ArrayQueue {
    private Object[] elements = new Object[5];
    private int size = 0;
    private int front = 0;

    public void enqueue(Object element) {
        if (size == elements.length) expand();
        elements[(front + size) % elements.length] = element;
        size++;
    }
    public Object dequeue() {
        if (size == 0) throw new RuntimeException("Очередь пуста");
        Object el = elements[front];
        front = (front + 1) % elements.length;
        size--;
        return el;
    }
    private void expand() {
        Object[] newElements = new Object[elements.length * 2];
        for (int i = 0; i < size; i++) newElements[i] = elements[(front + i) % elements.length];
        elements = newElements; front = 0;
    }
}

public class lab23_1 {
}
