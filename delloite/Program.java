package delloite;

import java.util.*;

public class Program {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Math = ");
        int Maths=sc.nextInt();
        System.out.println("Enter Phy = ");
        int Phy=sc.nextInt();
        System.out.println("Enter Chem = ");
        int Chem=sc.nextInt();
        System.out.println("Enter Computer = ");
        int Computer=sc.nextInt();
        System.out.println("Enter English = ");
        int English=sc.nextInt();

        int percentage=(Maths+Phy+Chem+Computer+English/500)*100;

        boolean isEng=(Maths>=85)&&(Phy>=75)&&(percentage>=75);
        boolean isMng=(Computer>=80)&&(English>=75)&&(percentage>=75);

        if(Maths<35 && Phy<35 && Chem<35 && Computer<35 && English<35){
            System.out.println("fail");
            return;
        }
if(isMng){
    System.out.println("Mng");
}
if (isEng){
    System.out.println("Eng");
}
if(isEng && isMng){
    System.out.println("Mng && Eng");
}
else{
    System.out.println("fail");
}
    }
}
