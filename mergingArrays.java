
import java.util.Scanner;
import java.util.Arrays;
class mergingArrays 
{
	public static void main(String[] args) 
	{
	Scanner sc = new Scanner(System.in);
	System.out.println("enter the array size");
	int[] a = new int[sc.nextInt()];
	System.out.println("enter the elements one by one");
	for(int i=0; i<=a.length-1; i++)
	{
		a[i]=sc.nextInt();
	}
	System.out.println("enter the array size");
	int [] b = new int[sc.nextInt()];
	System.out.println("enter the elements one by one");
	for(int i=0; i<=b.length-1; i++)
		{
		b[i]=sc.nextInt();
		}
	
		System.out.println(Arrays.toString(rajuMix(a,b)));
	}
	public static int[] rajuMix(int a[] , int b[])
	{
		int[] c = new int[a.length+b.length];
		for(int i=0; i<=c.length-1; i++)
		{
			if(i<a.length)
			{
				c[i]=b[i];
			}
			else 
			{
				c[i]=a[i-b.length];
			}
			
		
	}
	return c;
}
}
