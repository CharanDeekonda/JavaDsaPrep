package Sessions.Stringprogs;

public class Strcompress {
    public static void main(String[] args) {
        String s="aaabbbcccddeeeff";
        String ans="";
        char[] arr = s.toCharArray();
        int c=1;
        for(int i=1;i<arr.length;i++){
            if(arr[i]==arr[i-1]){
                c++;
            }
            else{
                ans+=arr[i-1];
                ans+=c;
                c=1;
            }
        }
        ans += arr[arr.length - 1];
        ans += c;

        System.out.println(ans);
    }

}
