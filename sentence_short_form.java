public class sentence_short_form 
{
    public static void main(String[] args) {
        String s1 = "Mangoes Are Yellow";
        for(int i = 0;i<s1.length();i++)
        {
            if(i == 0 || s1.charAt(i-1) == ' ')
            System.out.print(s1.charAt(i)+".");
        }
    }
    
}
