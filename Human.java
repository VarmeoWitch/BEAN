
public class Human implements Animal{
    private String name;
    private String rank;
    private int age;
    private int inteligence;
    private String gameGambleAddiction;
    private boolean homeless;

    //constructor
    public Human(String name, String rank, int age, int inteligence, String gameGambleAddiction, boolean homeless ){
        this.name = name;
        this.rank = rank;
        this.age = age;
        this.inteligence = inteligence;
        this.gameGambleAddiction = gameGambleAddiction;
        this.homeless = homeless;
    }

    @Override 
    public void eat(){
        System.out.println("eat");

    }

    @Override 
    public void stupidity(){
        System.out.println("STUPID");

    }

    @Override
    public void fight(){
        System.out.println("FIGHT FIGHT FIGHT FIGHT");

    }

    @Override
    public void  stupidfight(){
        System.out.println("YOUR SO STUPID FOR FIGHTING");


    }

    @Override
    public void drink(){
        System.out.println("Shinji crank that soja boy");


    }

}
