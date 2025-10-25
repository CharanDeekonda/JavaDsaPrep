public class CntSubArrSumEqltoK {
    static int findans(int[] arr,int k){
        int cnt=0;
        for(int i=1;i<arr.length;i++){
            arr[i]+=arr[i-1];
        }
        for(int i=0;i<arr.length;i++){
            if(arr[i]==k) cnt++;
            for(int j=0;j<i;j++){
                if(arr[i]-arr[j]==k){
                    cnt++;
                }
            }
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
