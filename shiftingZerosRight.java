/*
a[2,0,5,0,0,7,6]
outpu
[2,5,7,6,0,0,0] printing the zeros last in an array
*/
import java.util.Scanner;
import java.util.Arrays;
class shiftingZerosRight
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
		System.out.println(Arrays.toString(sortingZerosLast(a)));
	}
	public static int[] sortingZerosLast(int[] a)
	{
		for(int i=0; i<=a.length-1; i++)
		{
			if(a[i]==0)
			{
				for(int j=i+1; j<=a.length-1; j++)
				{
					if(a[j]!=0)
					{
						int temp=a[i];
						a[i]=a[j];
						a[j]=temp;
						break;
					}
				}
			}
		}
		return a;
	}
}
