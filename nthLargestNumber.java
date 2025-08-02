import java.util.Scanner;
import java.util.Arrays;
class nthLargestNumber 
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
	System.out.println("enter the nth largest value");
	int n = sc.nextInt();
System.out.println(nthValue(a,n));
	}

		public static int nthValue(int [] a,int n)
		{

			for(int i=0; i<=a.length-2; i++)
			{
				for(int j=i+1; j<=a.length-1; j++)
				{
				if(a[i]<a[j])
				{
					int temp=a[i];
					a[i]=a[j];
					a[j]=temp;
				}
			}
			}
			return a[n-1];

	}
}
