import java.util.Scanner;
import java.util.Arrays;
class leftShiftArray 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the array size!");
		int [] a = new int[sc.nextInt()];
		System.out.println("Enter the elements one by one");
		for(int i=0; i<=a.length-1; i++)
		{
			a[i]=sc.nextInt();
		}
System.out.println(Arrays.toString(leftShift(a)));
	}
	public static int[] leftShift(int[]a)
	{
		int temp=a[0];
		for(int i=0; i<a.length-1; i++)
		{
			a[i]=a[i+1];
		}
		a[a.length-1]=temp;
		return a;
	}
}
