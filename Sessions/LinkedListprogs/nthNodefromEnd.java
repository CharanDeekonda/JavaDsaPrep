import org.w3c.dom.Node;

public class nthNodefromEnd {
    static class Node {
        int data;
        Node next;
        Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    static void display(Node head){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
        System.out.println();
    }
    static int getNthFromLastapp1(Node head,int n){
        int m=size(head);
        int a=m-n;
        Node temp=head;
        for(int i=0;i<a;i++){
            temp=temp.next;
        }
        return temp.data;

    }
    static int size(Node head){
        Node temp=head;
        int cnt=0;
        while(temp!=null){
            cnt++;
            temp=temp.next;
        }
        return cnt;
    }
    static int getNthFromLastapp2(Node head,int n){  //optimal soln
        Node slow=head;
        Node fast=head;
        for(int i=0;i<n;i++){
            fast=fast.next;
        }
        while(fast!=null){
            slow=slow.next;
            fast=fast.next;
        }
        return slow.data;
    }
    public static void main(String[] args) {
        Node a=new Node(1);
        Node b=new Node(50);
        Node c=new Node(100);
        Node d=new Node(99);
        Node e=new Node(79);
        a.next=b;
        b.next=c;
        c.next=d;
        d.next=e;
        e.next=null;
        display(a);
        // int ans=getNthFromLastapp1(a, 3); //not optimal because we are traversing to find size(bruteforce)
        // System.out.println(ans);
        int ans2=getNthFromLastapp2(a, 3); // more effectient
        System.out.println(ans2);
    }
}
