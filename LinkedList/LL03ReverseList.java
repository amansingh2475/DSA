package LinkedList;
class CreateList<T>{
    Node head;
    class Node {
        T data;
        Node next;
        Node(){
            this.data = null;
            this.next = null;
        }
        Node(T data) {
            this.data = data;
            this.next = null;
        }
    }
    CreateList(){
        head = new Node();
    }

    public void insertFront(T data){
        Node newNode = new Node(data);
        newNode.next = this.head.next;  
        this.head.next = newNode;      
    }

    public void insertEnd(T data){
        Node newNode = new Node(data);
        newNode.next = null;
        Node temp = this.head;
        while(temp.next != null){
            temp = temp.next;
        }
        temp.next = newNode; 
    }

    public void insertKey(T data, T key){
        Node newNode = new Node(data);
        newNode.next = null;
        Node temp = this.head;
        boolean status = false;
        while(temp != null){
            if(temp.data == key) {
                status = true;
                break;
            }
            temp = temp.next;
        }
        if(status) {
            newNode.next = temp.next;
            temp.next = newNode;
        }
    }

    public Node remove(Node n){
        Node current = n;
        Node next = n.next;
        Node prev = null;
        while (current != null){
            next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }
        this.head.next = prev;
        return next;
    }

    public void reverse() {
        Node currNode = this.head.next;
        System.out.print("Reversed List : ");
        remove(currNode);
    }

    public void printList(){
        Node currNode = this.head.next; 
        System.out.print("LinkedList: ");
        while(currNode != null) {
            System.out.print(currNode.data + " ");
            currNode = currNode.next;
        }
        System.out.println();
    }
}
public class LL03ReverseList {
    public static void main(String[] args) {
        CreateList<Integer> list = new CreateList<>();
        list.insertEnd(9);
        list.printList();
        list.insertFront(5);
        list.printList();
        list.insertEnd(10);
        list.printList();
        list.insertKey(7,5);
        list.printList();
        list.insertKey(12,0);
        list.printList();
        list.insertKey(13,10);
        list.printList();
        list.insertFront(2);
        list.printList();

        list.reverse();
        list.printList();
    }
}
