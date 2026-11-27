package DataStructurePractise.java;

//A=And
//B=or
//C=Xor

public class StringBit {
    public static void main(String[] args) {
        String s="1C0C1C1A0B1";
        int ans=s.charAt(0)-'0';

        for(int i=1;i<s.length()-1;i+=2){
            int j=i+1;
            if(s.charAt(i)=='A'){
                ans=ans & (s.charAt(j)-'0');
            }
            else if(s.charAt(i)=='B'){
                ans=ans | (s.charAt(j)-'0');
            }
            else if(s.charAt(i)=='C'){
                ans=ans ^ (s.charAt(j)-'0');
            }
        }
        System.out.println(ans);
    }
}
