public class BankUser {
    

    public String name;
    public int total;
    public boolean stonck;

    // constructor
    public BankUser(String name, int total, boolean stonck) {
        this.name = name;
        this.total = total;
        this.stonck = stonck;

    }

    public void deposit(double depositAmount) {
        total += depositAmount;

    }

    public void withdraw(double withdrawAmount) {
        if ((double) total < withdrawAmount) {
            System.out.println("Nough");
        }
        else{
            total -= withdrawAmount;
        }


    }
    public String toString() {
        return "Name: " + this.name + "  Total: " + this.total;
        
    }



}

