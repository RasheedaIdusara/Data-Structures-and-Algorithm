package lk.rasheeda;

public class Deque {

    private int[] data;
    private int front;
    private int rear;
    private int capacity;
    private int size;

    public Deque() {

        capacity = 5;

        data = new int[capacity];

        front = -1;
        rear = -1;

        size = 0;

    }

    public void addLast(int value){

        if (isFull()) {
            throw new IllegalStateException("Deque is full");
        }

        if (isEmpty()) {
            front = 0;
            rear = 0;
        } else {
            rear = (rear + 1) % capacity;
        }

        data[rear]=value;
        size++;

    }

    public void addFirst(int value){

        if (isFull()) {
            throw new IllegalStateException("Deque is full");
        }

        if (isEmpty()) {
            front = 0;
            rear = 0;
        } else {
            front = (front - 1 + capacity) % capacity;
        }

        data[front]=value;
        size++;
    }

    public int removeFirst() {

        if (isEmpty()) {
            throw new IllegalStateException("Deque is empty");
        }

        int value = data[front];

        if (front == rear) {
            front = -1;
            rear = -1;
        } else {
            front = (front + 1) % capacity;
        }

        size--;

        return value;
    }

    public int removeLast() {

        if (isEmpty()) {
            throw new IllegalStateException("Deque is empty");
        }

        int value = data[rear];

        if (front == rear) {
            front = -1;
            rear = -1;
        } else {
            rear = (rear - 1 + capacity) % capacity;
        }

        size--;

        return value;
    }

    public boolean isFull() {
        return size == capacity;
    }

    public boolean isEmpty() {
        return size == 0;
    }

}
