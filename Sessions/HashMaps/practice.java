import java.util.*;
//24-10-25
public class practice {
    static Scanner sc = new Scanner(System.in);

    static int[] removedup(ArrayList<Integer> arr) {
        List<Integer> s = new ArrayList<>();
        for (int i : arr) {
            if (!s.contains(i))
                s.add(i);
        }
        int[] ans = new int[s.size()];
        int k = 0;
        for (int i : s) {
            ans[k++] = i;
        }
        return ans;
    }

    static void task1() {
        ArrayList<Integer> arr = new ArrayList<>();
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            arr.add(sc.nextInt());
        }
        LinkedHashSet<Integer> set = new LinkedHashSet<>();
        for (int i : arr) {
            set.add(i);
        }
        System.out.println(set);
    }

    static void task2() {
        int n = sc.nextInt();
        ArrayList<Integer> arr = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            arr.add(sc.nextInt());
        }
        LinkedHashMap<Integer, Integer> mp = new LinkedHashMap<>();
        for (int i : arr) {
            mp.put(i, mp.getOrDefault(i, 0) + 1);
        }
        int fans = 0, sans = 0, max1 = 0, max2 = 0;
        for (int i : mp.keySet()) {
            if (mp.get(i) > max1) {
                max2 = max1;
                sans = fans;
                max1 = mp.get(i);
                fans = i;
            } else if (mp.get(i) > max2 && mp.get(i) != max1) {
                max2 = mp.get(i);
                sans = i;
            }
        }
        System.out.println("FirtMax: " + fans + " SecondMax: " + sans);
        // ------------------(or)---------------------
        int fmax = 0;
        int smax = 0;
        for (int i : mp.values()) {
            if (i > fmax) {
                smax = fmax;
                fmax = i;
            } else if (i > smax && i != fmax) {
                smax = i;
            }
        }
        for (int i : mp.keySet()) {
            if (mp.get(i) == fmax) {
                System.out.println("First Max: " + i);
                break;
            }
        }
        for (int i : mp.keySet()) {
            if (mp.get(i) == smax) {
                System.out.println("Second Max: " + i);
                break;
            }
        }

    }

    static void task3() {
        String str = "i saw a hippopotamus near the marriage hall";
        String[] words = str.split(" ");
        LinkedHashMap<String, Integer> mp = new LinkedHashMap<>();
        for (String word : words) {
            int cnt = 0;
            for (int i = 0; i < word.length(); i++) {
                char ch = (word.charAt(i));
                if (ch == 'a'||ch == 'e'||ch == 'i'||ch == 'o'||ch == 'u')
                    cnt++;
            }
            mp.put(word, cnt);
        }
        System.out.println(mp);
        int max=Collections.max(mp.values());
        for(String key:mp.keySet()){
            if(mp.get(key)==max){
                System.out.println("Max Vowel word: "+key+" - "+max);
                break;
            }
        }
        String[] keys = new String[mp.size()];
        int k=0;
        for(String s:mp.keySet()){
            keys[k++]=s;
        }
        for (int i = 0; i < keys.length; i++) {
            for (int j = i + 1; j < keys.length; j++) {
                if (mp.get(keys[i]) > mp.get(keys[j])) { 
                    String temp = keys[i];
                    keys[i] = keys[j];
                    keys[j] = temp;
                }
            }
        }
        //------------------(or)---------------------
        //Arrays.sort(keys, (a, b) -> mp.get(a) - mp.get(b)); //custom sorting
        System.out.println(Arrays.toString(keys));
    }

    public static void main(String[] args) {
        // ArrayList<Integer> arr = new ArrayList<>();
        // int n=sc.nextInt();
        // for(int i=0;i<n;i++){
        // arr.add(sc.nextInt());
        // }
        // int[] ans=removedup(arr);
        // System.out.println(Arrays.toString(ans));
        // practice of hashmap
        // HashMap<Integer,Integer> mp=new HashMap<>();
        // mp.put(1,2);
        // mp.put(2,3);
        // mp.put(3,4);
        // for(int i:mp.keySet()){ //gives all the keys //mp.containsKey()
        // System.out.print(i+" ");
        // }
        // System.out.println();
        // for(int i:mp.values()){ //gives all the values //mp.containsValue()
        // System.out.print(i+" ");
        // }
        // System.out.println();
        // task1();
        // System.out.println();
        // task2();
        task3();
        sc.close();
    }
}
