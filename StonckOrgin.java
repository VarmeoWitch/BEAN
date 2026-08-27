public class StonckOrgin {


    public String name;
    public int price;
    public int shares;

    //constructor
    public StonckOrgin(String name, int price, int shares) {
        this.name = name;
        this.price = price;
        this.shares = shares;
    }

    public void stockDecrease(double stockDecrease) {
        price -= stockDecrease;
    }

    public void stockIncrease(double stockIncrease) {
        price += stockIncrease;
    }

}
