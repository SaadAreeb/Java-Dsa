package OOPS.java;

class bank {
    private String name;
    private double balance;

    public void Setbalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        } else {
            System.out.println("invalid balance");
        }
    }
    public void Setname(String name){
        this.name = name;
    }

    public double Getbalance() {
        return balance;
    }
    public String Getname() {
        return name;
    }
}
public class encapsulation {
    public static void main(String[] args) {
        bank b1=new bank();
        b1.Setname("Saad load");
        b1.Setbalance(9999);




    }
}
