import java.util.Scanner;
import java.util.Arrays;
class mergingTheArrayElementsIntoSingleArray 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the array size");
		int [] a = new int[sc.nextInt()];
		System.out.println("enter the values one by one");
		for(int i=0; i<=a.length-1; i++)
		{
			a[i] = sc.nextInt();
		}
		System.out.println("enter the array size");
			int[] b = new int[sc.nextInt()];
		System.out.println("Enter the values one by one");
		for(int i=0; i<=b.length-1; i++)
		{
			b[i] = sc.nextInt();
		}
System.out.println(Arrays.toString(mergElements(a,b)));
	}
	public static int[] mergElements(int[] a , int[] b)
	{
		int[] c = new int[a.length + b.length];
		for(int i=0; i<=c.length-1; i++)
		{
			if(i<a.length)
			{
			c[i]=a[i];
			}
			else
			{
				c[i]=b[i-a.length];
			}
		}
		return c;

}
}
