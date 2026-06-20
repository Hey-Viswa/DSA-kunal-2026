import java.util.*;

/**
 * Source: apna-college-dsa-sheet 1.pdf
 * Sequence: AP040
 * Question: Group Anagrams
 * Companies: Amazon, Adobe, Samsung
 */
public class AP040_Group_Anagrams {
    public static void main(String[] args) {

    }

    public static List<List<String>> groupAnagram(String[] strs) {
        List<List<String>> ans = new ArrayList();
        HashMap<String, List<String>> map = new HashMap<>();
        for (int i = 0; i < strs.length; i++) {
            char temp[] = strs[i].toCharArray();
            Arrays.sort(temp);
            String s = String.valueOf(temp);
            if (map.get(s) != null) {
                List<String> a = map.get(s);
                a.add(strs[i]);
                map.put(s, a);
            } else {
                List<String> a = new ArrayList<>();
                a.add((strs[i]));
                map.put(s,a);
            }
        }
        for(Map.Entry<String,List<String>> x : map.entrySet()){
            ans.add(x.getValue());

        }
        return ans;
    }
}
