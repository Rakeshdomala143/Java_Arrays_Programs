/*
a[17,5,25,84,9,37]
right shifting
a[5]=a[4]
a[4]=a[3]
a[3]=a[2]
a[2]=a[1]
a[1]=a[0]
here 0th place we can replace a deleted value that may stored in temp last value
a[0]=a[a.length-1]
final output
a[37,17,4,25,84,9]//
*/
import java.util.Scanner;
import java.util.Arrays;
class rightShiftArraynthRotation 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the array size");
		int [] a = new int[sc.nextInt()];
		System.out.println("enter the element one by one");
		for(int i=0; i<=a.length-1; i++)
		{
			a[i]=sc.nextInt();
		}
		System.out.println("enter the nth rotation");
		int n = sc.nextInt();
System.out.println(Arrays.toString(rightShiftElements(a,n)));
	}
	public static int[] rightShiftElements(int[] a,int n)
	{
		for(int j=1; j<=n; j++)
		{
		int temp = a[a.length-1];
		for(int i=a.length-1; i>=1; i--)
		{
			a[i]=a[i-1];
		}
		a[0]=temp;
		}
		return a;
	}
}
