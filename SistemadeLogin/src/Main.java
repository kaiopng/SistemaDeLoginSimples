import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
     Autentificação auth = new Autentificação();

     while (true){
         System.out.println("\n1 - Registrar ");
         System.out.println("2 - Login ");
         System.out.println("3 - Sair ");

         int option = sc.nextInt();
         sc.nextLine(); //limpa buffer


         if (option == 1) {
             System.out.print("Digite o usuário: ");
             String username = sc.nextLine();

             System.out.print("Digite a senha: ");
             String password = sc.nextLine();

             auth.register(username, password);

         } else if (option == 2) {
             System.out.println("Usuario");
             String username = sc.nextLine();

             System.out.println("Senha: ");
             String password = sc.nextLine();

             if (auth.login(username,password)){
                 System.out.println("Logado");
             }else {
                 System.out.println("Senha ou Usuario Errados!!!");
             }

         } else if (option == 3) {
             System.out.println("Saindo....");
             break;
         }


     }

    sc.close();

    }
}