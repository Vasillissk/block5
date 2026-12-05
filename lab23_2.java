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
    public static void main(String[] args) {
        System.out.println("Тест на связнгм списке");
        
        // 1. Создаем очередь строк
        LinkedQueue<String> queue = new LinkedQueue<>();
        
        System.out.println("1. Проверка пустой очереди:");
        System.out.println("   isEmpty() = " + queue.isEmpty());
        System.out.println("   size() = " + queue.size());

        // 2. Добавляем элементы
        System.out.println("Добавляем элементы: 'Алексей', 'Мария', 'Иван'");
        queue.enqueue("Алексей");
        queue.enqueue("Мария");
        queue.enqueue("Иван");
        
        System.out.println("size() после добавления = " + queue.size());
        System.out.println("element()= " + queue.element());

        // 3. Удаляем элементы (принцип FIFO)
        System.out.println("Удаляем из очереди (dequeue):");
        System.out.println("   Удален: " + queue.dequeue());
        System.out.println("   Теперь первый: " + queue.element());
        System.out.println("   size() = " + queue.size());

        // 4. Очистка очереди
        System.out.println("Вызов clear():");
        queue.clear();
        System.out.println("isEmpty() после очистки = " + queue.isEmpty());
        System.out.println("size() после очистки = " + queue.size());

        // 5. Проверка "защиты от дурака"
        System.out.println("Проверка защиты (удаление из пустой очереди):");
        try {
            queue.dequeue();
        } catch (RuntimeException e) {
            System.out.println("Поймана ошибка: " + e.getMessage());
        }
    }
}
