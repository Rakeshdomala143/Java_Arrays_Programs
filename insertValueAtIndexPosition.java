import java.util.Scanner;
import java.util.Arrays;
class insertValueAtIndexPosition 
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
		System.out.println("enter the element");
		int element = sc.nextInt();
		System.out.println("enter the index value");
		int index = sc.nextInt();
System.out.println(Arrays.toString(insertElementIndex(a,element,index)));
	}
	public static int[] insertElementIndex(int[] a, int element,int index)
	{
		int [] b = new int[a.length+1];
			for(int i=0; i<=b.length-1; i++)
		{
			if(i==index)
			{
				b[i]=element;
			}
			else if(i<index)
			{
				b[i]=a[i];
			}
			else
			{
				b[i]=a[i-1];
			}
		}
			return b;
}
}
