package DataStructurePractise.java.Strings.Medium;


//Input: strs = ["eat","tea","tan","ate","nat","bat"]
//
//Output: [["bat"],["nat","tan"],["ate","eat","tea"]]

import java.util.*;

public class GroupAnagram {
    public static void main(String[] args) {
        String[] s = {"eat", "tea", "tan", "ate", "nat", "bat"};

        Set<List<String>> set =new HashSet<>();

        List<String>sorted=new ArrayList<>();
        for (int i = 0; i < s.length; i++) {
            char[]arr = s[i].toCharArray();
            Arrays.sort(arr);

            String sort=new String(arr);
            sorted.add(sort);

            }
        for(int i=0;i<sorted.size();i++){

            List<String>l1=new ArrayList<>();

            for(int j=0;j<sorted.size();j++) {
                if (sorted.get(i).equals(sorted.get(j))) {
                    l1.add(s[j]);
                }
            }
            set.add(l1);
        }
        List<List<String>> ans = new ArrayList<>(set);
        System.out.println(ans);
    }
}



