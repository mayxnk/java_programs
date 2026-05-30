public class associativity
{
    public static void main(String[] args) 
    {
        int a = 6*5-32/2; //left to right
        System.out.println(a);
        //Precedence and associativity
        //++ , = -> Right to left

        int y = 7;
        int x = ++y*8; //64
        System.out.println(x);
    }
    
}
