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

        if (isFull()) {
            //throw new RuntimeException("Stack is full");
            resize(); //O(n)
        }

        Top++;
        data[Top] = value;

    }

    public int pop() {

        if (isEmpty()) {
            throw new RuntimeException("Stack is empty");
        }else {
            return data[Top--];
        }


    }

    public int peek() {
        if (isEmpty()) {
            throw new RuntimeException("Stack is empty");
        }

        return data[Top];
    }

    public boolean isEmpty() {
        return Top == -1;
    }

    public boolean isFull() {
        return Top == capacity-1;
    }

    private void resize() {

        capacity =  capacity*2;
        int[] newData = new int[capacity];

        for (int i = 0; i < Top; i++) {
            newData[i] = data[i];
        }

        data = newData;

    }


}
