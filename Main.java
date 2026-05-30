import java.util.Arrays;

class Main {
    public static void solve(int[] a)
    {
        int k = 0;
	for(int i : a)
	{
		if(i!=0)
		a[k++] = i;
	}
	for(int i = k;i<a.length;i++)
	a[i] = 0;
    }
    public static void main(String[] args)
{
    int []a = {3,0,5,2,1,0,8,0,4};
    solve(a);
    System.out.println(Arrays.toString(a));
}
}
