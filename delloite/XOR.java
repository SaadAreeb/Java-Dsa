package delloite;

//You are given an array ‘arr’ of positive integers. You are also given the
// array queries where queries[i] = [lefti, righti]. For each query I compute
// the XOR of elements from left to right (that is, arr[left] XOR arr[left + 1] XOR
// ... XOR arr[right] ). Display an array answer where answer[i] is the answer to
// the ith query.

public class XOR {
    public static void main(String[] args) {
        int[]nums={4,8,2,10};
        int length= nums.length;//4
        int row=2;
        int col=4;

        int[][]queries={
                {2,3},
                {1,3},
                {0,0},
                {0,3}
        };

        for(int i=0;i<length-1;i++){

        }
    }
}
