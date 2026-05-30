import java.io.*;
import java.util.*;

public class multithreaded_program_in_java 
{
    public static void main(String[] args) 
    {
        int arr[] = new int[5];
        
        Thread t1 = new Thread(new Runnable()
        {
            public void run()
            {
                synchronized(arr)
                {
                    Scanner sc = new Scanner(System.in);
                    System.out.println("Enter the elements : ");

                    for(int i = 0;i<5;i++)
                    arr[i] = sc.nextInt();
                }
                System.out.println("Writing Successfully !!!!!");
            }
        }
    }
    
}
