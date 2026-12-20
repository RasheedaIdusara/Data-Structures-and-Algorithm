package lk.rasheeda;

public class CircleQueue {

    int[] data;

    int front;
    int rear;

    int capacity;

    int size;

    public CircleQueue(){

        capacity=10;
        data = new int[capacity];

        front = -1;
        rear = -1;

    }

    public void enqueue(int value){

        if(isFull()){
            throw new IllegalStateException("Queue is full");
        }

        if (isEmpty()){

            front = 0;

        }

        rear = (rear + 1) % capacity;

        data[rear] = value;

        size++;



    }

    public int dequeue(){

        if (front == -1) {
            throw new IllegalStateException("Queue is empty");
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

    public int peek(){

        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }

        return data[front];

    }

    public boolean isFull(){

        return (rear+1)%capacity==front;

    }

    public boolean isEmpty(){
        return front==-1;
    }



}
