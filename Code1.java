import java.util.Scanner;

// login page 
// validation : with username and password
// if given username or password is wrong allow 3 times only

public class Code1 
{
 public static void main(String[] args) 
 {
    Scanner sc = new Scanner(System.in);
    String my_username= "Abinaya";
    String my_password= "Abik@789";   
    int i=1;
do
  {
    System.out.println("Enter Username:");
    String username=sc.next();
    System.out.println("Enter Password:");
    String password=sc.next();
  
    if(username==my_username  && password==my_password)
     {
        System.out.println("Welcome......");
     }
    else
     {
         System.out.println("Invalid");
         System.out.println("Want to give One more try then press 1 :");
         int ans = sc.nextInt();
         i++;
     }
    }while(i<=3);
  }
}  
