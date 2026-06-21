package MyArrayList_Implementation;

import java.util.Arrays;

public class MyArrayList<E> {


    private int size = 0;
    private int capacity = 10;
    private Object[] arr = new Object[capacity];

    private void grow(){
        int newSize = arr.length*2;
        arr = Arrays.copyOf(arr, newSize);
    }


    public void add(E data){
        if(size == arr.length)
            grow();
        arr[size++] = data;

    }


    public void remove(int index){
        if(index<0 || index > size)
            throw new ArrayIndexOutOfBoundsException("Out of bounds");
        for(int i=index; i<size-1; i++)
            arr[i] = arr[i+1];
        size--;


    }




    public E get(int index){
        if(index<0 || index>size)
            throw new ArrayIndexOutOfBoundsException("Out of Bounds");
        return (E) arr[index];
    }






    public void add(E data, int index){
        if(index < 0 || index > size)
            throw new ArrayIndexOutOfBoundsException("Out of Bounds");
        if(size == arr.length)
            grow();
        for(int i=size; i>index; i--){
            arr[i] = arr[i-1];
        }
        arr[index] = data;
        size++;

    }




    private int indexOf(E data){
        for(int i=0; i<size; i++)
            if(arr[i].equals(data))
                return i;
        return -1;

    }





    public void remove(E data){
        int index = indexOf(data);
        if(index != -1)
            remove(index);


    }




    public boolean contains(E data){
        return indexOf(data) != -1;
    }

    public boolean equals(MyArrayList<E> another){


        if(this.size != another.size)
            return false;
        for(int i=0; i<size; i++){
            if(!arr[i].equals(another.arr[i]))
                return false;
        }
        return true;

    }
    public int getCapacity() {
        return arr.length;
    }



    
    @Override
    public String toString(){
        StringBuilder res = new StringBuilder("[");
        for(int i=0; i<size; i++)
            res.append(arr[i]).append(", ");
        return res.substring(0, res.length()-2) + "]";
    }

}
