public class Twosum {
    static boolean is2sum(int[] arr,int t){
        int n=arr.length;
        int l=0,r=n-1;
        //int sum=0;
        while(l<=r){
            int sum=arr[l]+arr[r];
            if(sum<t)
                l++;
            else if(sum>t)
                r--;
            else{
                System.out.println("Pairs:"+l+","+r);
                return true;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        int[] arr={-1,-2,-3,-4,-5};
        int target=-8;
        boolean ans=is2sum(arr,target);
        System.out.println(ans);
    }


    // public static int closestSum(int[] arr, int target) {
    //     Arrays.sort(arr); // make sure array is sorted

    //     int left = 0;
    //     int right = arr.length - 1;
    //     int closestSum = arr[left] + arr[right];

    //     while (left < right) {
    //         int sum = arr[left] + arr[right];

    //         // Update closestSum if needed
    //         if (Math.abs(sum - target) < Math.abs(closestSum - target)) {
    //             closestSum = sum;
    //         }

    //         // Move pointers
    //         if (sum < target) {
    //             left++;
    //         } else if (sum > target) {
    //             right--;
    //         } else {
    //             return sum; // exact match
    //         }
    //     }

    //     return closestSum;
    // }
}
