package Sessions.HashMaps;

import java.util.*;
public class pin {
    public static void main(String[] args) {
        int a=7180;
        int b=2191;
        int c=8084;

        int u1=a%10;
        int t1=(a%100)/10;
        int h1=(a%1000)/100;
        int th1=a/1000;
        int u2=b%10;
        int t2=(b%100)/10;
        int h2=(b%1000)/100;
        int th2=b/1000;
        int u3=c%10;
        int t3=(c%100)/10;
        int h3=(c%1000)/100;
        int th3=c/1000;
        int[] arr={u1,t1,h1,th1,u2,t2,h2,th2,u3,t3,h3,th3};
        int max=arr[0],min=arr[0];
        for(int i:arr){
            if(i>max) max=i;
            if(i<min) min=i;
        }
        Map<Integer,Integer> map=new HashMap<>();
        for(int i:arr){
            map.put(i,map.getOrDefault(i,0)+1);
        }
        int max2=-1;int ansmax=-1;
        int min2=13;int ansmin=13;
        for(int k:map.keySet()){
            int f=map.get(k);
            if(f>max2){
                max2=f;
                ansmax=k;
            }
            if(f<min2){
                min2=f;
                ansmin=k;
            } else if(f==min2 && k<ansmin){
                ansmin=k;
            }
        }
        int ans=(max*1000)+(min*100)+(ansmax*10)+ansmin;
        System.out.println(ans); // Output: 9082
    }
}