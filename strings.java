import java.util.Scanner;
public class strings
{
    public static void main(String[] args) 
    {
        //String is a class in JAVA,but it can be used as a data type
        String name;
        name = new String("Mayank");
        System.out.println(name);

        String name2= "Harry";
        System.out.println(name2);

        //Strings are immutable and cannot be changed

        //Different ways to print in JAVA
        int a = 6;
        float b = 5.6454f;
        System.out.printf("The value of a is %d and value of b is %1.2f\n",a,b);

        Scanner sc = new Scanner(System.in);
        String st = sc.next();
        System.out.println(st);
    }
    
}
