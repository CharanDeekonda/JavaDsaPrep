package Sessions.HashMaps;

import java.util.*;

public class GroupAnagram {
    public static String[][] groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();

        for (String s : strs) {
            char[] chars = s.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);
            if(!map.containsKey(key)) {
                map.put(key, new ArrayList<>());
            }
            map.get(key).add(s);
        }

        // Convert List<List<String>> → String[][]
        String[][] result = new String[map.size()][];
        int i = 0;
        for (List<String> group : map.values()) {
            result[i++] = group.toArray(new String[0]);
        }

        return result;
    }

    public static void main(String[] args) {
        String[] words = {"eat","tea","tan","ate","nat","bat"};
        String[][] result = groupAnagrams(words);

        for (String[] group : result) {
            System.out.println(Arrays.toString(group));
        }
    }
}
