import java.util.ArrayList;

public class Autentificação {
        private ArrayList<User> users = new ArrayList<>();

    //cadastro de usuario
    public void register(String username ,String password){
        users.add(new User (username, password));

        System.out.println("Usuário cadastrado");

    }
    //login
    public boolean login(String username, String password){
     for (User user : users){
         if (user.username.equals(username) &&  user.password.equals(password)){
             return true;
         }
     }
     return false;
    }

}
