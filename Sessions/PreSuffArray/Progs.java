public class Progs {
    static void printarr(int[] arr){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    static int[] calprefix(int[] arr){
        int[] prefix=new int[arr.length];
        prefix[0]=arr[0];
        for(int i=1;i<arr.length;i++){
            prefix[i]=prefix[i-1]+arr[i];
        }
        return prefix;
    }
    static int[] calsuffix(int[] arr){
        int[] suffix=new int[arr.length];
        suffix[arr.length-1]=arr[arr.length-1];
        for(int i=arr.length-2;i>=0;i--){
            suffix[i]=suffix[i+1]+arr[i];
        }
        return suffix;
    }
    static boolean findans(int[] arr){
        int[] prefix=calprefix(arr);
        int[] suffix=calsuffix(arr);
        for(int i=0;i<arr.length-1;i++){
            if(prefix[i]==suffix[i+1]){
                return true;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        int[] arr={1,3,2,4,5};
        printarr(arr);
        int[] pre=calprefix(arr);
        printarr(pre);
        int[] suff=calsuffix(arr);
        printarr(suff);
        boolean ans=findans(arr);   //problem-1
        System.out.println(ans);
    }
}
