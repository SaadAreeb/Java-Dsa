package DataStructurePractise.java.Recursion;

public class Bsearch {
    public static void main(String[] args) {
        int [] arr ={1,2,3,4,5,6,7,8,9};
        int target=6;
        int start=0;
        int end=arr.length-1;
        int ans=search(arr,target,start,end);
        System.out.println(ans);
    }
    static int search(int [] arr,int target,int start,int end){
        if(start>end){
            return -1;
        }
            int mid=start+(end-start)/2;
            if(target==arr[mid]){
                return mid;
            }
            if(target>arr[mid]){
                start=mid+1;
            }
            if(target<arr[mid]){
                end=mid-1;
            }
           return search(arr,target,start,end);
    }
}
