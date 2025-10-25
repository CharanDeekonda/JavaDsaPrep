package Sessions.SlidingWindowprogs;

public class Kadanesalgo {
    public static void main(String[] args) {
        //int arr[]={5,4,-1,7,8};
        int arr[]={-2,1,-3,4,-1,2,1,-5,4};
        int n=arr.length;
        int curr=0,max=arr[0];
        for(int i=0;i<n;i++){
            curr=Math.max(arr[i], curr+arr[i]);
            if(curr>max) max=curr;
        }
        System.out.println(max);
    }
}
