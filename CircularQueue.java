import java.util.*;

public class CircularQueue {
    private String[] phases;
    private int front;
    private int rear;
    private int size;
    private int capacity;

    public CircularQueue(String[] phases) {
        capacity = phases.length;
        this.phases = new String[capacity];
        front = 0;
        rear = -1;
        size = 0;

        for (String phase : phases) {
            enqueue(phase);
        }
    }

    public void enqueue(String phase) {
        if (size == capacity) {
            return;
        }

        rear = (rear + 1) % capacity;
        phases[rear] = phase;
        size++;
    }

    public String peek() {
        if (isEmpty()) {
            return null;
        }
        return phases[front];
    }

    public String next() {
        if (isEmpty()) {
            return null;
        }

        String current = phases[front];
        front = (front + 1) % capacity;
        return current;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int getSize() {
        return size;
    }

    public String[] getPhases() {
        String[] result = new String[size];

        for (int i = 0; i < size; i++) {
            result[i] = phases[(front + i) % capacity];
        }

        return result;
    }
}