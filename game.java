import java.util.*;
import java.util.Scanner;

import javax.sql.rowset.spi.SyncResolver;
class judge
{
   private int password = 2316;
   public boolean check(int p)
   {
      if(p==password)
      return true;
      else
      return false;
   }
}
class game
{
   public static void main(String args[])
   {
      int score=0,p=0;
      Scanner sc = new Scanner(System.in);
      Random r = new Random();
      System.out.println("*****WELCOME TO THE GAME*****");
      System.out.println("  NAME PLACE ANIMAL THING");
      long t = System.currentTimeMillis();
      long end = t + 10000;
      judge j = new judge();
      while(true)
      {
         System.out.println("Main Menu");
         System.out.println("_________");
         System.out.println("1.Play Game");
         System.out.println("2.Exit game");
         System.out.println("Rule: You will have only 12 seconds to type all the four names and it would be checked by judge");
         System.out.println("Enter your choice(Only  1 or 2 are valid options)");
         int choice = sc.nextInt();
         if(choice != 1 && choice != 2)
         {
            System.out.println("Wrong choice entered");
            continue;
         }
         System.out.println("Enter Player Name");
            String player_name = sc.nextLine();
         switch(choice)
         {
            case 1 :
            System.out.println("GAME STARTS NOW!!!!!");
            int run = 3,total=0;
              char c = (char)(r.nextInt(26) + 'a');
              System.out.println("Your Character is "+c);
              String name,place,animal,thing;
              while(System.currentTimeMillis()<end)
             {
                name = sc.nextLine();
                place = sc.nextLine();
                animal = sc.nextLine();
                thing = sc.nextLine();
             }
             System.out.println("Time Out!!!!");
             int pass;
             while(true)
             {
                System.out.println("Enter password for Judge");
                pass = sc.nextInt();
                if(j.check(pass)==true)
                {
                  //  System.out.println(name);
                  //  System.out.println(place);
                  //  System.out.println(animal);
                  //  System.out.println(thing);
                   System.out.println("Enter score :");
                   score = sc.nextInt();
                   break;
                }
                else
                continue;
             }
             total += score;
            }
            System.out.println("EXIT  FROM  GAME");
         }   
      System.out.println("Total score is "+total);
      
      
    
      //System.out.println(player_name+" total score is "+total);
   }
}
   
