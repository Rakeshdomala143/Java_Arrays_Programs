
/*
a[12,13,17,2,6]
[2,13,17,6,12] only even elements can be ascending order sorted
*/
import java.util.Scanner;
import java.util.Arrays;
class evenElementArrangingAscendingOrderInTheGivenArray 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the array size");
		int [] a= new int[sc.nextInt()];
		System.out.println("enter the elements one by one");
		for(int i=0; i<=a.length-1; i++)
		{
			a[i]=sc.nextInt();
		}
		System.out.println(Arrays.toString(evenElement(a)));
	}
	public static int[] evenElement(int[] a)
	{
		for(int i=0; i<=a.length-1; i++)
		{
			if(a[i]%2==0)
			{
			for(int j=i+1; j<=a.length-1; j++)
			{
				if(a[i]>a[j]&&a[j]%2==0)
				{
					int temp=a[i];
					a[i]=a[j];
					a[j]=temp;
				}
			}
			}
		}
			return a;
		}
}


