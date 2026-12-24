package lk.rasheeda;

public class PriorityQueue {

    private int[] data;
    private int[] piority;


    private int capacity;
    private int size;

    public PriorityQueue(){

        capacity=5;

        data=new int[capacity];

        piority=new int[capacity];

        size=0;

    }

    public void enqueue(int value,int priority){

        if(isFull()){
            throw new IllegalStateException("Queue is full");
        }

        data[size]=value;
        piority[size]=priority;

        size++;
    }

    public int dequeue(){
        if(isEmpty()){
            throw new IllegalStateException("Queue is empty");
        }

        int highestIndex = 0;

        for (int i = 0; i < size ; i++) {

            if (piority[i] < piority[highestIndex]) {

                highestIndex=i;

            }

        }

        int value = data[highestIndex];

        for (int i = highestIndex; i < size-1; i++) {

            data[i]=data[i+1];
            piority[i]=piority[i+1];

        }

        size--;

        return value;
    }

    public boolean isEmpty(){
        return size==0;
    }

    public boolean isFull(){
        return size==capacity;
    }

}
