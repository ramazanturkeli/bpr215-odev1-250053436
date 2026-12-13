import java.util.NoSuchElementException;

public class CircularArrayQueue<T> implements SimpleQueue<T> {
    private Object[] elements;
    private int head;
    private int tail;
    private int size;

    public CircularArrayQueue() {
        this.elements = new Object[4];
        this.head = 0;
        this.tail = 0;
        this.size = 0;
    }

    @Override
    public void enqueue(T item) {
        if (size == elements.length) {
            resize();
        }
        elements[tail] = item;
        tail = (tail + 1) % elements.length;
        size++;
    }

    private void resize() {
        Object[] newElements = new Object[elements.length * 2];
        for (int i = 0; i < size; i++) {
            newElements[i] = elements[(head + i) % elements.length];
        }
        elements = newElements;
        head = 0;
        tail = size;
    }

    @Override
    @SuppressWarnings("unchecked")
    public T dequeue() {
        if (isEmpty()) {
            throw new NoSuchElementException("Kuyruk bos.");
        }
        T item = (T) elements[head];
        elements[head] = null;
        head = (head + 1) % elements.length;
        size--;
        return item;
    }

    @Override
    @SuppressWarnings("unchecked")
    public T peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Kuyruk bos.");
        }
        return (T) elements[head];
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public int size() {
        return size;
    }

    public int capacity() {
        return elements.length;
    }

    @Override
    public String toString() {
        if (isEmpty()) {
            return "[]";
        }
        String result = "[";
        for (int i = 0; i < size; i++) {
            result += elements[(head + i) % elements.length];
            if (i < size - 1) {
                result += ", ";
            }
        }
        result += "]";
        return result;
    }
}