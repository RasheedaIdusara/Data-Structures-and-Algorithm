package lk.rasheeda;

public class Test{

    public static void main(String[] args) {

        lk.rasheeda.Array arr = new Array();

        arr.add(1);
        arr.add(2);
        arr.add(3);
        arr.add(4);
        arr.add(5);
        arr.add(6);

        System.out.println(arr.getSize());

        arr.delete(4);

        System.out.println(arr.toString());

        arr.find(5);

        //arr.findbyvalue(2);



    }

}
