package delloite.programming;

import java.util.HashMap;
import java.util.HashSet;

public class ChocolateDist {
    public static void main(String[] args) {

        int n = 4;
        int[] choco = {1, 1, 2, 2, 3, 4, 1, 2, 4};
        HashMap<Integer,Integer>map=new HashMap<>();

        for(int i=0;i<choco.length;i++){
            map.put(choco[i],map.getOrDefault(choco[i],0)+1);
        }

        for (int i = 1; i <= n; i++) {
            System.out.println("Child " + i + ": " + map.getOrDefault(i, 0) + " chocolates");
        }
    }
}

