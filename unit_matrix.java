import java.util.*;

public class unit_matrix
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size of matrix :");
        int size = sc.nextInt();
        int arr[][] = new int[size][size];
        for(int i = 0;i<size;i++)
        {
            for(int j= 0;j<size;j++)
            {
                arr[i][j] = 0;
                if(i == j)
                arr[i][j] = 1;
            }
        }
        System.out.println("Unit matrix : ");
        for(int i = 0;i<size;i++)
        {
            for(int j = 0;j<size;j++)
            {
                System.out.print(arr[i][j]+" ");
            }
            System.out.println("");
        }
    }
    
}
