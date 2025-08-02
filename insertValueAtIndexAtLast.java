import java.util.Scanner;
import java.util.Arrays;
class insertValueAtIndexAtLast 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the array size");
		int [] a = new int[sc.nextInt()];
		System.out.println("Enter the array one by one");
		for(int i=0; i<=a.length-1; i++)
		{
			a[i]=sc.nextInt();
		}
		System.out.println("enter the element");
		int element = sc.nextInt();
		System.out.println(Arrays.toString(insertElement(a,element)));

	}
	public static int[] insertElement(int[] a, int element)
	{
		int [] b = new int[a.length+1];
		for(int i=0; i<=a.length-1; i++)
		{
		b[i]=a[i];
		}
	b[b.length-1]=element;
	return b;
}
}
