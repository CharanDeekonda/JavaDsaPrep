package Sessions.LinkedListprogs;

public class RevLL {
    //Reverse a Linked List
    static class Node{  
        int data;  
        Node next;  
        Node(int d)  
        {  
            data = d;  
            next = null;  
        }  
    }
    static Node reverseList(Node head){
        Node temp=head,prev=null,next;
        while(temp!=null){
            next=temp.next;
            temp.next=prev;
            prev=temp;
            temp=next;
        }
        return prev;
    }

    public static void main(String[] args) {
    // Create linked list: 1 -> 2 -> 3 -> 4 -> 5
    Node head = new Node(1);
    head.next = new Node(2);
    head.next.next = new Node(3);
    head.next.next.next = new Node(4);
    head.next.next.next.next = new Node(5);

    // Print original list
    System.out.print("Original List: ");
    Node temp = head;
    while (temp != null) {
        System.out.print(temp.data + " ");
        temp = temp.next;
    }
    System.out.println();

    // Reverse the list
    head = reverseList(head);

    // Print reversed list
    System.out.print("Reversed List: ");
    temp = head;
    while (temp != null) {
        System.out.print(temp.data + " ");
        temp = temp.next;
    }
    System.out.println();
}
}
