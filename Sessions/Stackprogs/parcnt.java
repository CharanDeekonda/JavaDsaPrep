import java.util.*;
public class parcnt {
    static int findans(String s){
        char[] arr = s.toCharArray();
        int n = arr.length;
        int[] pre= new int[n];
        int cnt = 0;
        for (int i = 0; i < n; i++) {
            pre[i] = cnt;
            if (arr[i] == '(') cnt++;
        }
        int[] suf = new int[n];
        cnt = 0;
        for (int i = n - 1; i >= 0; i--) {
            suf[i] = cnt;
            if (arr[i] == ')') cnt++;
        }

        for (int i = 1; i <=n; i++) {
            if (pre[i-1] == suf[i]) return i;
        }
        return 0;
    }
    static int findans2(String s){
        int tc=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)==')') tc++;
        }
        int op=0;
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(c==')') tc--;
            else if(c=='(') op++;
            if(op==tc) return i+1;
        }
        return 0;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String str=sc.next();
        int ans=findans(str);
        System.out.println(ans);
        int ans2=findans2(str);
        System.out.println(ans2);
        sc.close();
    }
}
