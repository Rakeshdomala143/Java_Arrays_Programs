import java.util.Scanner;
import java.util.Arrays;
class merging3ArraysIntoAsingleArray 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the array size");
		int [] a = new int[sc.nextInt()];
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
		System.out.println("enter the array size");
		int [] c = new int[sc.nextInt()];
		System.out.println("enter the elements one by one");
		for(int i=0; i<=c.length-1; i++)
		{
			c[i]=sc.nextInt();
		}
		System.out.println(Arrays.toString(merging3Arrays(a,b,c)));
	}
	public static int[] merging3Arrays(int[]a,int[]b,int[]c)
	{
		int [] d = new int[a.length+b.length+c.length];
		for(int i=0; i<=d.length-1; i++)
		{
			
		if(i<a.length )
		{
			d[i]=a[i];
		}
		else if(i<a.length+b.length)
			{
			d[i]=b[i-a.length];
			}

		   else
		{
				d[i]=c[i-(a.length+b.length)];
		}
	}

		return d;
	}
	}


