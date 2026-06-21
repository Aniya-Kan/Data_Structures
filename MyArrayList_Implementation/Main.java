package MyArrayList_Implementation;

public class Main {

    public static void main(String[] args) {

        MyArrayList<Integer> list = new MyArrayList<>();
        MyArrayList<Integer> list2 = new MyArrayList<>();

        list2.add(1);
        list2.add(4);
        list2.add(100);



        for(int i = 0; i < 10; i++)
            list.add(i);

        System.out.println(list);

        list.add(10);
        System.out.println(list);

        System.out.println(list.get(0));

        list.remove(0);
        System.out.println(list);


        System.out.println("__________________________________________");
        list.add(101, 0);
        System.out.println(list);

        list.remove((Integer) 101);
        System.out.println(list);

        System.out.println(list.contains(10));


        System.out.println("__________________________________________");
        System.out.println(list2);
        System.out.println(list.equals(list2));


    }
}


