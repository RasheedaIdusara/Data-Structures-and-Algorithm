package lk.rasheeda;

public class Array {

    private int[] data;

    private int capacity = 10;

    private int size;

    public Array() {
        data=new int[capacity];
    }

    public  void add(int value){

        if(size < capacity){

            data[size++]=value;
        }
    }

    public int getSize(){
        return size;
    }

    @Override
    public String toString() {

        StringBuilder sb=new StringBuilder();

        sb.append("[");

        for (int i = 0; i < size; i++) {

            sb.append(data[i]);

            if(i!=size-1) {

                sb.append(",");

            }

        }

        sb.append("]");

        return sb.toString();

    }

    public void set(int index,int value){

        if(index<0 || index>size){
            throw new IndexOutOfBoundsException("index out of bounds");
        }

        data[index]=value;
    }

    public void  remove(int index){

        if(index<0 || index>size){
            throw new IndexOutOfBoundsException("index out of bounds");
        }

        for(int i=index;i<size-1;i++){
            data[i]=data[i+1];
        }

        size--;

    }

    public void add(int value,int index){
//        if(index<0 || index>size){
//            throw new IndexOutOfBoundsException("index out of bounds");
//        }
//
//        if(size<capacity){
//            data[index]=value;
//            size++;
//        }

        if(index<0 || index>size){
            throw new IndexOutOfBoundsException("index out of bounds");
        }

        if(size >= capacity){
            throw new IndexOutOfBoundsException("capacity out of bounds");
        }

        for (int i = size ; i > index ; i--) {
            data[i]=data[i-1];
        }

        data[index]=value;
        size++;
    }

//    public void find(int index){
//        if(index>size){
//            throw new IndexOutOfBoundsException("index out of bounds");
//        }
//
//
//        System.out.println(data[index]);
//    }
//
//    public void findbyvalue(int value){
//
//        for (int i = 0 ; i < size ; i++){
//
//              if(data[i] == value){
//
//                  System.out.println(i);
//                  break;
//
//              }
//
//
//
//        }
//
//
//    }

    public int find(int value){

        for(int i=0;i<size;i++){
            if(data[i]==value){
                return i;
            }
        }

        return -1;

    }

    public void delete(int value){

        for (int i = 0; i < size; i++) {

            if(data[i]==value){

                for (int j = i; j < size-1; j++){
                    data[j]=data[j+1];
                }

                size --;
                break;



            }




        }





    }
}
