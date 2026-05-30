import java.util.Scanner;

public class user_input 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter an integer");
        int a = sc.nextInt();
        //System.out.println("number is "+a);
        boolean b1 = sc.hasNextInt();
        System.out.println(b1);

        String str = sc.next();//for single word
        String str1 = sc.nextLine();//for a line with spaces
        System.out.println(str);
    }
    
}
