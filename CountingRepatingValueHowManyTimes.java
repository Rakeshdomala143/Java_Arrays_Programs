/*

*/
import java.util.Scanner;
class CountingRepatingValueHowManyTimes 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the array size");
		int[] a = new int [sc.nextInt()];
		System.out.println("enter the values");
		for(int i=0; i<=a.length-1; i++)//creating array
		{
			a[i] = sc.nextInt();
		}
	System.out.println("enter the element");//entering element and that element should be counting which is present in the array or not
	int element = sc.nextInt();
	System.out.println(count(a,element));
	}
	public static int count(int[] a,int element)//passing arguments
	{
		int count=0;//counting the values
		for(int i=0; i<=a.length-1; i++)
		{
			if(a[i]==element)//example:
			{
				count++;
			}
		}
		return count;


	}
}
