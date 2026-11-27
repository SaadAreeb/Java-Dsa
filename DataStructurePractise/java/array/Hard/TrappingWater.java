package DataStructurePractise.java.array.Hard;

//Input: height = [4,2,0,3,2,5]
//Output: 9

public class TrappingWater {
    public static void main(String[] args) {
        int []height={4,2,0,3,2,5};
        int left=0;
        int right= height.length-1;
        int maxLeft=0;
        int maxRight=0;
        int trapped=0;
        while(left<right){

            //smaller side ko pehle process krengey

            if (height[left] < height[right]) {

                //1st condition par work

                if (height[left] >= maxLeft) {
                    maxLeft = height[left];
                } else {
                    trapped += maxLeft - height[left];
                }
                left++;
            }
            else
            {

             //2nd condition pr work

            if(height[right]>=maxRight){
                maxRight=height[right];
            }
            else{
                trapped+=maxRight-height[right];
            }
            right--;
            }
        }
        System.out.println(trapped);
    }
}
