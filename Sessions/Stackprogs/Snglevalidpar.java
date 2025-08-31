package Sessions.Stackprogs;

public class Snglevalidpar {
    static boolean isValid(String s){
        int c=0;
        for(char ch:s.toCharArray()){
            if(ch=='(') c++;
            else if(ch==')') c--;
            if(ch<0) return false;
        }
        return c==0;
    }
    public static void main(String[] args) {
        String s="((()))()";
        boolean ans = isValid(s);
        System.out.println(ans);
        String s1="((())(()";
        boolean ans1 = isValid(s1);
        System.out.println(ans1);
    }
}
