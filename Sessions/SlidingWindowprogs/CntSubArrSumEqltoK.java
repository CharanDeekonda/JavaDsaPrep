import java.util.*;

public class CntSubArrSumEqlK { //we are finding the cnt of sub arrs with sum=k
    static int findans(int[] arr,int k){ //using Hashmaps
        Map<Integer,Integer> mp=new HashMap<>();
        mp.put(0,1);
        int sum=0,cnt=0;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
            if(mp.containsKey(sum-k)){
                cnt+=mp.get(sum-k);
            }
            mp.put(sum,mp.getOrDefault(sum,0)+1);
        }
        return cnt;
    }
 public static void main(String[] args) {
    int[] arr={10,5,2,7,1,-10};
    int k=15;
    int cnt=findans(arr,k);
    System.out.println(cnt);
 }   
}
