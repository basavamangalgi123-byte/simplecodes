import java.util.Scanner;
public class sc {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the age");
        int age = sc.nextInt();
        if (age >= 18) {
            System.out.println("candidate is eligible to vote");
         } else{
            System.out.println("candidate is not eligible to vote");

            
        }
    }
}
