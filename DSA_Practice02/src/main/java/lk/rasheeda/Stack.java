package lk.rasheeda;

public class Stack {

    private int[] data;

    private int Top;

    private int capacity;

    public Stack() {

        capacity = 10;
        Top = -1;
        data = new int[capacity];

    }

    public void push(int value) {

        if (Top == capacity-1) {
            throw new RuntimeException("Stack is full");
        }

        Top++;
        data[Top] = value;

    }

    public int pop() {

        if (Top == -1) {
            throw new RuntimeException("Stack is empty");
        }else {
            return data[Top--];
        }


    }


}
