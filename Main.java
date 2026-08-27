public class Main {
    public static void main(String[] args) {
        Human yuvaan = new Human(null, null, 0, 0, null, false);
        Candy quiz = new Candy(args.length > 0 ? args[0] : "Reeses", 5);

        Bank bankCo = new Bank();

        bankCo.addUser(new BankUser("Chicago", 6000, true));
        bankCo.addUser(new BankUser("KP", 5, true));
        bankCo.addUser(new BankUser("Elle", 20000000, false));
        bankCo.addUser(new BankUser("Cooper", 500, true));
        bankCo.addUser(new BankUser("Nikhil", 1, false));
        bankCo.addUser(new BankUser("Cameron", 100, true));

        Stonck stocks = new Stonck();
        

        //quiz.eat(3);


        //printing out the bank info

        System.out.println(bankCo.getTotal(1));
        System.out.println(bankCo.getUser("KP").toString());


    }

}

