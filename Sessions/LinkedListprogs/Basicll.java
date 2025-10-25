//import java.util.*;
public class Basicll {
    public static class Node {
        int data;
        Node next;
        Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    static void printall1(Node head,int n){
        Node temp=head;
        for(int i=1;i<=n;i++){
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
    }
    static void printall2(Node head){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
    }
    static void printall3(Node head){
        if(head==null){
            return;
        }
        System.out.print(head.data+" ");
        printall3(head.next);
    }
    static void printallrev(Node head){
        if(head == null){return ;}
        printallrev(head.next);
        System.out.print(head.data+" ");
    }
    static int findlength(Node head){
        int cnt=0;
        Node temp=head;
        while(temp!=null){
            cnt++;
            temp=temp.next;
        }
        return cnt;
    }
    static int findlength2(Node head){
        if(head==null){
            return 0;
        }
        return findlength2(head.next)+1;
    }
    static class linkedlist {
        Node head=null;
        Node tail=null;
        void insertatEnd(int data){
            Node temp=new Node(data);
            if(head==null){
                head=temp;
            }
            else{
                tail.next=temp;
            }
            tail=temp;
        }
        void insertatStart(int data){
            Node temp=new Node(data);
            if(head==null){
                head=temp;
                tail=temp;     //inseratEnd(data);  this works same
            }
            else{
                temp.next=head;
                head=temp;
            }

        }
        void insertAt(int idx,int data){
            Node t=new Node(data);
            Node temp=head;
            if(idx==0){
                insertatStart(data);
                return;
            }
            else if(idx==size()){
                insertatEnd(data);
                return;
            }
            for(int i=1;i<=idx-1;i++){
                temp=temp.next;
            }
            t.next=temp.next;
            temp.next=t;
        }
        int getElementAt(int idx){
            Node temp=head;
            for(int i=0;i<idx;i++){
                temp=temp.next;
            }
            return temp.data;
        }
        void deleteAt(int idx){
            idx=idx-1;
            Node temp=head;
            if(idx==0){
                head=head.next;
                return;
            }
            for(int i=1;i<=idx;i++){
                temp=temp.next;
            }
            temp.next=temp.next.next;
            tail=temp;
        }
        void display(){
            Node temp=head;
            while(temp!=null){
                System.out.print(temp.data+" ");
                temp=temp.next;
            }
            System.out.println();
        }
        int size(){
            int cnt=0;
            Node temp=head;
            while(temp!=null){
                cnt++;
                temp=temp.next;
            }
            return cnt;
        }
    }
    // static void movelasttofront(Node head){
    //     Node temp=head;
    //     int size=size(temp);
    //     for(int i=0;i<size-2;i++){
    //         temp=temp.next;
    //     }
    //     Node last=temp.next;
    //     temp.next=null;
    //     last.next=head;
    //     head=last;
    // }
    public static void main(String[] args) {
        Node a=new Node(5);
        Node b=new Node(3);
        Node c=new Node(9);
        Node d=new Node(8);
        Node e=new Node(16);
        a.next=b;
        b.next=c;
        c.next=d;
        d.next=e;
        e.next=null;
        // System.out.println(a.next.data);
        // System.out.println(a.next.next.data);
        // System.out.println(a.next.next.next.data);
        // System.out.println(e.next);
        //printall1(a,5);       //with size
        //system.out.println();
        //printall2(a);         //without size
        //system.out.println();
        // printall3(a);        //recursive
        // System.out.println();
        // printallrev(a);      //reverse print
        // int len1=findlength(a);
        // System.out.println("Length : "+len1);
        // int len2=findlength2(a);
        // System.out.println("Length : "+len2);
        linkedlist ll=new linkedlist();
        ll.insertatEnd(5);
        ll.insertatEnd(3);
        ll.insertatEnd(9);
        ll.insertatStart(1);
        ll.insertatEnd(20);
        ll.insertatStart(25);
        ll.insertAt(3, 79);
        ll.insertAt(6, 99);
        ll.display();
        int get=ll.getElementAt(3);
        System.out.println(get);
        ll.deleteAt(5);
        ll.display();
        // movelasttofront(a);
        // ll.display();
    }
}
