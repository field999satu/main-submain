import com.npru.se.SubMain; 
import java.util.Scanner;

public class test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //name
        IO.print("Enter your name : ");
        String name = sc.nextLine();
        IO.print("youname is , " + name + "\n");
        //age
        IO.print("Enter your age : ");
        int age = sc.nextInt();
        IO.print("your age is , " + age + "\n");
        boolean isVote = (age >= 18);   
        
        
        IO.println("youname is " + name + " and your age is " + age);
        
        if(isVote){
            IO.println(name.toUpperCase() + " you can vote");
        } else {
            IO.println(name.toUpperCase() +"you cannot vote");
        }
 /*       
        int amount_of_Student = 20;
        double price = 25.50;
        
        System.out.printf("number of student is : %d %n", amount_of_Student);
        System.out.printf("price is : %.2f %n", price);
        
        String productname = "mocha coffee";
        System.out.printf("%s :%.2f \n", productname, price);
        
        SubMain sub = new SubMain();
        sub.HellowSubmain();
*/
    }

}
