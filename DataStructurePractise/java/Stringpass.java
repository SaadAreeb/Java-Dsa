package DataStructurePractise.java;

public class Stringpass {
    //At least 4 character
    //atleast one numeric digit
    //atleast one capital letter
    //must not have space or slash
    //starting chracter must not be a number

    static boolean pass(String s){

        int len=s.length();
        if(len<4){
            return false;
        }

        if(Character.isDigit(s.charAt(0))){
            return false;
        }

        boolean hasDigit=false;
        boolean hasUppercase=false;

      for(int i=0;i<s.length();i++){

          if(Character.isDigit(s.charAt(i))){
              hasDigit=true;

          }
          if(s.charAt(i)=='/' || s.charAt(i)==' '){
              return false;
          }
          if(Character.isUpperCase(s.charAt(i))){
              hasUppercase=true;

          }
       }
        return hasDigit && hasUppercase;

    }
    public static void main(String[] args) {
        String s="ba167";

        if(pass(s)){
            System.out.println(1);
        }
        else System.out.println(0);
    }
}
