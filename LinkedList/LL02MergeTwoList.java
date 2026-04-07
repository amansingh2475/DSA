package LinkedList;

import LinkedList.CreateList;

class CreateList<T> {
    Node head;

    class Node {
        T data;      // Generic data element
        Node next;   // Reference to next node

        //Default constructor - creates empty node
        public Node() {
            data = null;
            next = null;
        }
        //Constructor with data
        public Node(T d) {
            data = d;
            next = null;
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

    public void merge(CreateList<T> l2 ) {
        // Traverse to the last node of list1
        Node L1Node = this.head;
        Node L2Node = l2.head;
        while(L1Node.next != null) {
            L1Node = L1Node.next;
        }
        // Connect last node of list1 to first actual data node of list2 (skip dummy head)
        L1Node.next = L2Node.next;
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
public class LL02MergeTwoList {
    public static void main(String[] args){
        CreateList<Integer> list1 = new CreateList<Integer>();
        CreateList<Integer> list2 = new CreateList<Integer>();
        list1.insertFront(1);
        list1.insertFront(2);
        list1.insertEnd(3);
        list1.insertEnd(4);
        list1.printList();
        list2.insertFront(5);
        list2.insertEnd(6);
        list2.printList();
        // Merge the list list1 fter list2 and return the result as list 1
        list1.merge(list2);
        System.out.println("Merged List :-");
        list1.printList();
    }
}
