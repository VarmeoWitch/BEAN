import java.util.ArrayList;


public class Bank {
    public ArrayList<BankUser> users = new ArrayList<BankUser>();


    //method to add users
    public void addUser(BankUser user){
        //how to add user
        users.add(user);

    }

    public BankUser getUser(String name){
        for (int i = 0; i < users.size(); i++) {
            if(users.get(i).name == name){
                return users.get(i);

            }
        }
        return null;
        

    }

    public BankUser getTotal(int total){
        for (int i = 0; i < users.size(); i++) {
            if(users.get(i).total == total){
                return users.get(i);

            }
        }
        return null;
        

    }



}
