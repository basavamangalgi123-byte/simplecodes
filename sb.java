import java.util.Scanner;
public class sb {
    public static void main(String args[]){
        String username = "basava";
        String password = "1234";
        Scanner sc = new Scanner(System.in);
        System.out.println("enter user name");
        String inputuser = sc.nextLine();
        
        if (username.equals(inputuser)){
            System.out.println("name is correct");
            System.out.println("enter password");
        String inputpass = sc.nextLine();

            if(password.equals(inputpass)){
                System.out.println("password is correct , login successful");
            } else {
                System.out.println("incorrect password");
            }

        } else {
            System.out.println("login failed");
        }
    }
    
}
