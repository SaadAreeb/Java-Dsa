package delloite;

public class DnumBnum {
    public static void main(String[] args) {
        int dnum=12345;
        int bnum=10000;

        String d=Integer.toString(dnum);
        String b=Integer.toString(bnum);

        char[]ch=d.toCharArray();
        char[]ch2=b.toCharArray();



        StringBuilder sb=new StringBuilder();
        for(int i=0;i<ch.length;i++){
            if(ch2[i]=='1'){
                sb.append(ch[i]);
            }
        }
        String ans=sb.toString();
        int anaser=Integer.parseInt(ans);
        System.out.println(anaser);
    }
}
