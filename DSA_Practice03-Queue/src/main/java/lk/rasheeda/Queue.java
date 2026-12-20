package lk.rasheeda;

public class Queue {

    private int [] data;

    private int front;
    private int rear;

    private int capacity;

    public Queue() {

        front = -1;
        rear = -1;

        capacity = 5;

        data = new int[capacity];

    }

//    public void enqueue(int value) {
//
//        if (rear == capacity-1) {
//
//            throw new RuntimeException("queue is full");
//
//        }
//        rear++;
//        queue[rear] = value;
//        front = 0;
//
//    }
//
//    public int dequeue() {
//
//        if (front == -1 && rear == -1) {
//            throw new RuntimeException("queue is empty");
//        }
//
//        front++;
//        rear--;
//
//        return queue[front];
//
//
//    }

    public boolean isEmpty() {
        return front == -1;
    }

    public boolean isFull() {
        return rear == capacity-1;
    }

    public void enqueue(int value){

        if(isFull()){

            throw new RuntimeException("Queue is full");

        }

        if(isEmpty()){

            front = 0;

        }

        rear++;
        data[rear] = value;

    }

    public int dequeue(){

        if(isEmpty()){
            throw new RuntimeException("Queue is empty");
        }

        int value = data[front];

        if (front == rear) {
            front = -1;
            rear = -1;
        }else  {
            front++;
        }

        System.out.println("DEQUEUE FRONT: " + front + " DEQUEUE REAR: " + rear);

        return value;

    }

}
