import java.util.*;

public class NextPermutations {
    static void findans(int[] arr){
        int n=arr.length;
        int x=-1;
        int y=-1;
        for(int i=n-2;i>=0;i--){
            if(arr[i]<arr[i+1]){
                x=i;break;
            }
        }
        if(x==-1){
            reverse(arr,0);return;
        }
        else{
            for(int i=n-1;i>=0;i++){
                if(arr[i]>arr[x]){
                    y=i;break;
                }
            }
        }
        swap(arr,x,y);
        reverse(arr,x+1);
    }
    static void swap(int[] arr,int i,int j){
        int t=arr[i];
        arr[i]=arr[j];
        arr[j]=t;
    }
    static void reverse(int[] arr,int s){
        int i=s,j=arr.length-1;
        while(i<j){
            swap(arr,i,j);
            i++;j--;
        }
    }
    public static void main(String[] args) {
        int[] arr={1,1,5};
        System.out.println(Arrays.toString(arr));
        findans(arr);
        System.out.println(Arrays.toString(arr));
    }
}
