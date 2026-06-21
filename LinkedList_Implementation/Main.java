package LinkedList_Implementation;


class MyDoubleLinkedList<E>{
    private class Node{
        E data;
        Node prev;
        Node next;

        public Node(E data, Node prev, Node next){
            this.data = data;
            this.prev = prev;
            this.next = next;
        }
    }

    private int size;
    private Node head;
    private Node tail;

    public MyDoubleLinkedList(){
        size = 0;
        tail = head = null;
    }






    public void push_front(E data){
        if(head == null){
            head = new Node(data, null, null);
            tail = head;
            size++;
            return;
        }
        Node node = new Node(data, null, head);
        head.prev = node;
        head = node;
        size++;
    }


    public void push_back(E data){
        if(tail == null){
            tail = new Node(data, null, null);
            head = tail;
            size++;
            return;
        }
        Node node  = new Node(data, tail, null);
        tail.next = node;
        tail = node;
        size++;
    }




    public E get(int index){
        if(index < 0 || index >=size)
            throw new IndexOutOfBoundsException();
        Node cur;
        if(index < size / 2){
            cur = head;
            for(int i =0; i<index; i++){
                cur = cur.next;
            }
        }
        else{
            cur = tail;
            for(int i = size-1; i>=index; i--){
                cur = cur.prev;
            }
        }
        return cur.data;
    }



    public void pop_front(){
        if(head==null) return;
        if(head == tail){
            head = tail = null;
        }
        else{
        head = head.next;
        head.prev = null;
        }
        size--;


    }

    public void pop_back(){
    if(tail == null) return;
    if(tail == head){
        tail = head = null;
    }
    else{
        tail = tail.prev;
        tail.next = null;
    }
    size--;
    }





    public void add(E data, int index){
        if(index<0 || index >=size){
            throw new IndexOutOfBoundsException("");
        }
        if(index == 0){
            push_front(data);
            return;}

        if(index == size -1){
            push_back(data);
            return;
        }
        Node cur;
        if(index < size / 2){
            cur = head;
            for(int i = 0; i<index; i++){
                cur = cur.next;
            }

        }
        else{
            cur = tail;
            for(int i =size-1; i>=index; i--){
                cur = cur.prev;
            }
            cur = cur.next;
        }
        Node node = new Node(data, cur.prev, cur);
        cur.prev.next = node;
        cur.prev = node;
        size++;
    }


    public void remove(int index){
        if(index < 0 || index >= size)
            throw new IndexOutOfBoundsException("");
        if(index == 0){
            pop_front();
            return;
        }
        if(index == size -1){
            pop_back();
            return;
        }
        Node cur;
        if(index < size / 2){
            cur = head;
            for(int i = 0; i<index ; i++){
                cur = cur.next;
            }

        }
        else {
            cur = tail;
            for(int i=size -1; i>=index; i--){
                cur = cur.prev;
            }
        }
        cur.prev.next = cur.next;
        cur.next.prev = cur.prev;
        size--;

    }

    @Override
    public String toString(){
        StringBuilder res = new StringBuilder("[");
        Node cur = head;
        while(cur!=null){
            res.append(cur.data).append(", ");
            cur = cur.next;
        }
        return size == 0? "[]" : res.substring(0, res.length()-2) + "]";
    }



}
//------------------------------------------------------------------------------------------------

class MyLinkedList<E>{
    private class Node{
        E data;
        Node next;
        public Node(E data, Node next){
            this.data = data;
            this.next = next;
        }
    }

    private int size;
    private Node head;
    public MyLinkedList(){
        size = 0;
        head = null;
    }


    public void push_front(E data){
        head = new Node(data, head);
        size++;
    }


    public void push_back(E data){
        if(head == null){
            head = new Node(data, null);
            size++;
            return;
        }
        Node cur = head;
        while(cur.next != null){
            cur = cur.next;
        }
        cur.next = new Node(data, null);
        size++;
    }






    public E get(int index){
        if(index < 0 || index >= size)
            throw new IndexOutOfBoundsException("");
        Node cur = head;
        for(int i = 0; i<index; i++){
            cur = cur.next;
        }
        return cur.data;
    }





    public void pop_front(){
        if(head == null) return;
        head = head.next;
        size--;
    }


    public void pop_back() {
        if(head == null) return;
        if(head.next == null){
            head = null;
            size--;
            return;

        }
        Node cur =head;
        while(cur.next.next != null){
            cur = cur.next;
        }
        cur.next = null;
        size--;

    }


    public void add(E data, int index){
        if(index < 0 || index >=size)
            throw new IndexOutOfBoundsException("");

        if(index == 0){
            push_front(data);
            return;
        }
        Node cur = head;
        for(int i=0; i<index -1; i++){
            cur = cur.next;
        }
        cur.next = new Node(data, cur.next);
        size++;
    }


    public void remove(int index) {
        if(index < 0 || index >= size)
            throw new IndexOutOfBoundsException();

        if(index == 0){
            pop_front();
            return;
        }
        Node cur = head;
        for(int i=0; i<index-1; i++){
            cur = cur.next;

        }
        cur.next = cur.next.next;
        size--;

    }


    @Override

    public String toString() {
        StringBuilder res = new StringBuilder("[");
        Node cur = head;
        while(cur != null) {
            res.append(cur.data).append(", ");
            cur = cur.next;
        }
        return size == 0 ? "[]" : res.substring(0, res.length()-2) + "]";
    }

}

public class Main {
    public static void main(String[] args) {
        MyDoubleLinkedList<Integer> doublinked = new MyDoubleLinkedList<>();
        MyLinkedList<Integer> linked = new MyLinkedList<>();

        System.out.println("Double Linked List:");
        for(int i = 0; i < 10; i++)
            doublinked.push_back(i);

        for(int i = 0; i < 10; i++)
            linked.push_back(i);

        System.out.println(doublinked);
        System.out.println("Pop back and front");
        doublinked.pop_front();
        doublinked.pop_back();
        System.out.println(doublinked);

        System.out.println("Push back and front");
        doublinked.push_front(90);
        doublinked.push_back(0);
        System.out.println(doublinked);

        System.out.println("Remove");
        doublinked.remove(0);
        System.out.println(doublinked);

        System.out.println("Add");
        doublinked.add(20, 5);
        System.out.println(doublinked);

        System.out.println("Get");
        System.out.println(doublinked.get(4));

        System.out.println("___________________________________________________");
        System.out.println("Linked List:");
        System.out.println(linked);

        System.out.println("Pop back and front");
        linked.pop_front();
        linked.pop_back();
        System.out.println(linked);

        System.out.println("Push back and front");
        linked.push_front(90);
        linked.push_back(0);
        System.out.println(linked);

        System.out.println("Remove");
        linked.remove(0);
        System.out.println(linked);

        System.out.println("Add");
        linked.add(20, 5);
        System.out.println(linked);

        System.out.println("Get");
        System.out.println(linked.get(4));




    }
}