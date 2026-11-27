package DataStructurePractise.java.Greedy;

import java.util.Arrays;

public class ShortestJobFIrst {
    public static void main(String[] args) {
        int[]Jobs={4,3,7,1,2};

        Arrays.sort(Jobs);
        int time=0;
        int waittime=0;

        for(int i=0;i< Jobs.length;i++){
            waittime+=time;
            time+=Jobs[i];

        }
        System.out.println("Total Waiting Time = " + waittime);
        System.out.println("Total Execution Time = " + time);

        double avg = (double) waittime / Jobs.length;

        System.out.println("Average Waiting Time = " + avg);



    }
}
