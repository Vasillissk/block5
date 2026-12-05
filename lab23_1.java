package block5;

// 1. МОДУЛЬ (Все статическое)
/**
 * Реализация очереди в виде модуля (все компоненты статические).
 * Представляет собой одну глобальную очередь на всю программу.
 */
class ArrayQueueModule {
    private static Object[] elements = new Object[5];
    private static int size = 0;
    private static int front = 0;

    /* 
     * Инвариант класса:
     * 1. 0 <= size <= elements.length
     * 2. 0 <= front < elements.length
     * 3. Элементы хранятся в диапазоне от front до (front + size - 1) % elements.length
     */

    /**
     * Предусловие: element != null
     * Постусловие: size увеличивается на 1, элемент добавляется в конец очереди
     */
    public static void enqueue(Object element) {
        if (size == elements.length) {
            expand();
        }
        elements[(front + size) % elements.length] = element;
        size++;
    }

    /**
     * Предусловие: size > 0 (очередь не пуста)
     * Постусловие: возвращается первый элемент, состояние очереди не меняется
     */
    public static Object element() {
        if (size == 0) throw new RuntimeException("Очередь пуста");
        return elements[front];
    }

    /**
     * Предусловие: size > 0 (очередь не пуста)
     * Постусловие: возвращается первый элемент, size уменьшается на 1, элемент удаляется
     */
    public static Object dequeue() {
        if (size == 0) throw new RuntimeException("Очередь пуста");
        Object el = elements[front];
        elements[front] = null;
        front = (front + 1) % elements.length;
        size--;
        return el;
    }

    public static int size() {
        return size;
    }

    public static boolean isEmpty() {
        return size == 0;
    }

    public static void clear() {
        elements = new Object[5];
        size = 0;
        front = 0;
    }

    /**
     * Вспомогательный метод для расширения массива при его заполнении.
     * Постусловие: емкость массива увеличивается вдвое, элементы сохраняют порядок.
     */
    private static void expand() {
        Object[] newElements = new Object[elements.length * 2];
        for (int i = 0; i < size; i++) {
            newElements[i] = elements[(front + i) % elements.length];
        }
        elements = newElements;
        front = 0;
    }
}

/**
 * Реализация очереди в виде абстрактного типа данных (ADT).
 * Методы статические, но принимают ссылку на экземпляр очереди в качестве первого аргумента.
 */
class ArrayQueueADT {
    private Object[] elements = new Object[5];
    private int size = 0;
    private int front = 0;

    /* 
     * Инвариант класса:
     * 1. 0 <= size <= elements.length
     * 2. 0 <= front < elements.length
     * 3. Элементы хранятся в диапазоне от front до (front + size - 1) % elements.length
     */

    /**
     * Предусловие: q != null, element != null
     * Постусловие: размер очереди q увеличивается на 1, элемент добавляется в конец
     */
    public static void enqueue(ArrayQueueADT q, Object element) {
        if (q.size == q.elements.length) {
            expand(q);
        }
        q.elements[(q.front + q.size) % q.elements.length] = element;
        q.size++;
    }

    /**
     * Предусловие: q != null, q.size > 0 (очередь не пуста)
     * Постусловие: возвращается первый элемент, состояние очереди не меняется
     */
    public static Object element(ArrayQueueADT q) {
        if (q.size == 0) throw new RuntimeException("Очередь пуста");
        return q.elements[q.front];
    }

    /**
     * Предусловие: q != null, q.size > 0 (очередь не пуста)
     * Постусловие: возвращается первый элемент, размер очереди уменьшается на 1
     */
    public static Object dequeue(ArrayQueueADT q) {
        if (q.size == 0) throw new RuntimeException("Очередь пуста");
        Object el = q.elements[q.front];
        q.elements[q.front] = null;
        q.front = (q.front + 1) % q.elements.length;
        q.size--;
        return el;
    }

    public static int size(ArrayQueueADT q) {
        return q.size;
    }

    public static boolean isEmpty(ArrayQueueADT q) {
        return q.size == 0;
    }

    public static void clear(ArrayQueueADT q) {
        q.elements = new Object[5];
        q.size = 0;
        q.front = 0;
    }

    /**
     * Вспомогательный метод для расширения массива конкретного экземпляра очереди.
     * Предусловие: q != null, q.size == q.elements.length
     * Постусловие: емкость массива увеличена, элементы сохраняют порядок
     */
    private static void expand(ArrayQueueADT q) {
        Object[] newElements = new Object[q.elements.length * 2];
        for (int i = 0; i < q.size; i++) {
            newElements[i] = q.elements[(q.front + i) % q.elements.length];
        }
        q.elements = newElements;
        q.front = 0;
    }
}

class ArrayQueue {
    private Object[] elements = new Object[5];
    private int size = 0;
    private int front = 0;

    /* 
     * Инвариант класса:
     * 1. 0 <= size <= elements.length
     * 2. 0 <= front < elements.length
     * 3. Элементы хранятся в диапазоне от front до (front + size - 1) % elements.length
     */

    /**
     * Предусловие: element != null
     * Постусловие: size увеличивается на 1, элемент добавляется в конец очереди
     */
    public void enqueue(Object element) {
        if (size == elements.length) expand();
        elements[(front + size) % elements.length] = element;
        size++;
    }

    /**
     * Предусловие: size > 0 (очередь не пуста)
     * Постусловие: возвращается первый элемент, size уменьшается на 1, элемент удаляется из очереди
     */
    public Object dequeue() {
        if (size == 0) throw new RuntimeException("Очередь пуста");
        Object el = elements[front];
        elements[front] = null;
        front = (front + 1) % elements.length;
        size--;
        return el;
    }

    /**
     * Предусловие: size > 0 (очередь не пуста)
     * Постусловие: возвращается первый элемент, состояние очереди не меняется
     */
    public Object element() {
        if (size == 0) throw new RuntimeException("Очередь пуста");
        return elements[front];
    }
}

public class lab23_1 {
    public static void main(String[] args) {
        System.out.println("Тест на массиве (ArrayQueue)");
        
        ArrayQueue queue = new ArrayQueue();
        System.out.println("Очередь пуста? " + queue.isEmpty());
        System.out.println("Текущий размер: " + queue.size());

        System.out.println("\nДобавляем элементы: 'A', 'B', 'C'");
        queue.enqueue("A");
        queue.enqueue("B");
        queue.enqueue("C");
        
        System.out.println("Размер после добавления: " + queue.size());
        System.out.println("Первый элемент (element): " + queue.element());

        System.out.println("\nУдаляем первый элемент (dequeue): " + queue.dequeue());
        System.out.println("Новый первый элемент: " + queue.element());
        System.out.println("Размер после удаления: " + queue.size());

        System.out.println("\nВызываем clear()...");
        queue.clear();
        System.out.println("Очередь пуста после очистки? " + queue.isEmpty());

        System.out.println("\nПроверка защиты от дурака (извлечение из пустой очереди):");
        try {
            queue.dequeue();
        } catch (RuntimeException e) {
            System.out.println("Ожидаемая ошибка: " + e.getMessage());
        }
    }
}
