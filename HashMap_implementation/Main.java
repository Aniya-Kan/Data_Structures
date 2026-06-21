package HashMap_implementation;

import java.util.*;

// Lab 3
// Implement HashMap & HashSet

class MyArrayList<E> {
    private int size =0;
    private int capacity = 10;
    private Object[] arr = new Object[capacity];

    private void grow(){
        int newSize = arr.length*2;
        arr = Arrays.copyOf(arr, newSize);
    }

    public void add(E data) {
        if (size == arr.length)
            grow();
        arr[size++] = data;
    }

    public void remove(int index) {
        if (index < 0 || index >= size)
            throw new ArrayIndexOutOfBoundsException("Out of Bounds");

        for (int i = index; i < size - 1; i++)
            arr[i] = arr[i + 1];
        arr[--size] = null;
    }

    public E get(int index) {
        return (E) arr[index];
    }

    public void add(E data, int index) {
        if (index >= arr.length)
            grow();
        arr[index] = data;
        if (index >= size)
            size = index + 1;
    }

    public void remove(E data) {
        for (int i = 0; i < size; i++) {
            if (Objects.equals(arr[i], data)) {
                remove(i);
                return;
            }
        }
    }

    public boolean contains(E data) {
        for (int i = 0; i < size; i++) {
            if (Objects.equals(arr[i], data))
                return true;
        }
        return false;
    }

    public boolean equals(MyArrayList<E> another) {
        if (this.size != another.size)
            return false;
        for (int i = 0; i < size; i++) {
            if (!Objects.equals(this.arr[i], another.arr[i]))
                return false;
        }
        return true;
    }

    public int getCapacity() {
        return arr.length;
    }

    public int size() {
        return size;
    }

    @Override
    public String toString() {
        StringBuilder res = new StringBuilder("[");
        for (int i = 0; i < size; i++)
            res.append(arr[i]).append(", ");
        if (size > 0)
            return res.substring(0, res.length() - 2) + "]";
        return "[]";
    }
}

class MyHashMap<K, V> {
    private class Node {
        int hash;
        K key;
        V value;
        Node next;

        public Node(int hash, K key, V value, Node next) {
            this.hash = hash;
            this.key = key;
            this.value = value;
            this.next = next;
        }

        @Override
        public String toString() {
            return key + "=" + value;
        }
    }

    private MyArrayList<Node> table = new MyArrayList<>();
    private int size =0;
    private final float coeff = 0.75f;
    private int bound;


    public MyHashMap(){
        for(int i=0; i<table.getCapacity(); i++){
            table.add(null);

        }
        bound = (int)(table.getCapacity() * coeff);
    }


    public void put(K key, V value) {
        int hash = key.hashCode();
        int index = Math.abs(hash) % table.getCapacity();

        Node node = table.get(index);

        if(node == null){
            table.add(new Node(hash, key, value, null), index);
            size++;
        }
        else{
            Node current = node;
            while(true){
                if(current.hash == hash && current.key.equals(key)){
                    current.value = value;
                    return;
                }
                if(current.next == null)
                    break;

                current = current.next;

            }
            current.next = new Node(hash, key, value, null);
            size++;
        }
        if(size>bound){
            rehash();
        }

    }

    public V get(K key) {
        int hash = key.hashCode();
        int index = Math.abs(hash) % table.getCapacity();
        Node node = table.get(index);

        while (node != null) {
            if (node.hash == hash && node.key.equals(key))
                return node.value;
            node = node.next;
        }
        return null;
    }

    public void remove(K key) {
        int hash = key.hashCode();
        int index = Math.abs(hash) % table.getCapacity();

        Node node = table.get(index);
        Node prev = null;

        while(node != null){

            if(node.hash == hash && node.key.equals(key)){
                if(prev == null){
                    table.add(node.next, index);
                } else {
                    prev.next = node.next;
                    size--;
                    return;


                }
                prev = node;
                node = node.next;



            }

        }
    }

    private void rehash() {
        MyArrayList<Node> oldTable = table;

        table = new MyArrayList<>();
        for(int i=0; i< oldTable.getCapacity()*2; i++){
            table.add(null);
        }

        size = 0;
        bound = (int) (table.getCapacity() * coeff);


        for (int i = 0; i < oldTable.getCapacity(); i++) {
            Node node = oldTable.get(i);
            while (node != null) {
                put(node.key, node.value);
                node = node.next;
            }
        }
    }

    public List<K> keys() {
        List<K> keys = new ArrayList<>();

        for (int i = 0; i < table.getCapacity(); i++) {
            Node node = table.get(i);
            while (node != null) {
                keys.add(node.key);
                node = node.next;
            }
        }

        return keys;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("{");
        for (int i = 0; i < table.getCapacity(); i++) {
            Node node = table.get(i);
            while (node != null) {
                sb.append(node).append(", ");
                node = node.next;
            }
        }
        if (sb.length() > 1)
            return sb.substring(0, sb.length() - 2) + "}";
        return "{}";
    }
}

class MyHashSet<K> {
    private static final Object PRESENT = new Object();
    private MyHashMap<K, Object> map = new MyHashMap<>();

    public void add(K key) {
        map.put(key, PRESENT);
    }

    public boolean contains(K key) {
        return map.get(key) != null;
    }

    public void remove(K key) {
        map.remove(key);
    }

    @Override
    public String toString() {
        return map.keys().toString();
    }
}

public class Main {

    public static void main(String[] args) {
        MyHashMap<String, Integer> map = new MyHashMap<>();

        map.put("One", 1);
        map.put("Two", 2);
        map.put("Three", 3);
        map.put("Four", 4);
        map.put("Four", 100);
        map.put("Aa", 1);
        map.put("BB", 2);

        System.out.println(map);
        System.out.println(map.get("One"));

        map.remove("Two");
        System.out.println(map);

        MyHashSet<String> set = new MyHashSet<>();
        set.add("A");
        set.add("B");
        set.add("A");

        System.out.println(set);
        System.out.println(set.contains("Five"));

        set.remove("B");
        System.out.println(set);
    }
}