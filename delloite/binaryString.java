package delloite;

public class binaryString {
    public static void main(String[] args) {
        String a="1011";
        String b="1101";

        int num1=Integer.parseInt(a,2);
        int num2=Integer.parseInt(b,2);



        int sum=num1+num2;

        System.out.println(Integer.toBinaryString(sum));
    }
}
