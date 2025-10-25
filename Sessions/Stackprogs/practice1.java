import java.util.*;
public class practice1 {
    static void task1(){
        Stack<Integer> st=new Stack<>();
        st.push(10);
        st.push(20);
        st.push(10);
        st.push(50);
        System.out.println(st);
        System.out.println(st.pop());
        System.out.println(st.peek());
        System.out.println(st.isEmpty());
        System.out.println(st.size());
    }
    static void task2(){
        Queue<Integer> q=new LinkedList<>();
        q.add(10);
        q.add(20);
        q.add(80);
        q.add(60);
        q.remove();
        System.out.println(q);
        System.out.println(q.peek());
    }
    static void task3(){
        PriorityQueue<Integer> pq=new PriorityQueue<>();
        pq.add(30);
        pq.add(5);
        pq.add(20);
        pq.add(25);
        pq.add(10);
        pq.add(12);
        pq.add(55);
        System.out.println(pq);
        while(!pq.isEmpty()){
            System.out.print(pq.poll()+" ");
        }
    }
    public static void main(String[] args) {
        //task1();//stack
        //task2();//queue
        task3();//priority queue
    }
}
