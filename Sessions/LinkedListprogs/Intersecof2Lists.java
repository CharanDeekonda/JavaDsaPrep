import org.w3c.dom.Node;

public class Intersecof2Lists {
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
    static Node findIntersection(Node a,Node p){
        Node t1=a;
        Node t2=p;
        while(t1!=null && t2!=null){
            if(t1.data==t2.data){
                return t1;
            }
            else if(t1.data<t2.data){
                t1=t1.next;
            }
            else{
                t2=t2.next;
            }
        }
        return null;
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
        Node p=new Node(8);
        Node q=new Node(7);
        Node r=new Node(100);
        Node s=new Node(99);
        Node t=new Node(79);
        p.next=q;
        q.next=r;
        r.next=s;
        s.next=t;
        t.next=null;
        display(p);
        Node ans=findIntersection(a,p);
        System.out.println(ans.data);
    }
}
