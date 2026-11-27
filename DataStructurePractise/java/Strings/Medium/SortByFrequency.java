package DataStructurePractise.java.Strings.Medium;
import java.util.*;

//Input: s = "tree"
//Output: "eert"
public class SortByFrequency {
    public static void main(String[] args) {
        String s = "tree";
        HashMap<Character, Integer> map = new HashMap<>();
        char[] ch = s.toCharArray();
        for (char c : ch) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        StringBuilder ans=new StringBuilder();
        while(!map.isEmpty()){
            char maxChar = ' ';
            int maxFreq = 0;
            for (char key : map.keySet()) {
                if (map.get(key) > maxFreq) {
                    maxFreq = map.get(key);
                    maxChar = key;
                }
            }

            // Step 4: us character ko repeat karo
            for (int i = 0; i < maxFreq; i++) {
                ans.append(maxChar);
            }

            // Step 5: map se remove karo
            map.remove(maxChar);
        }
        System.out.println(ans.toString());
    }
}
