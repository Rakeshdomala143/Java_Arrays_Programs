import java.util.Scanner;
import java.util.Arrays;//[12,76.90]
class bubbleSortDescendingOrder 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the array size");
		int [] a = new int[sc.nextInt()];// memory created
		System.out.println("enter the array one by one");
		for(int i=0; i<=a.length-1; i++)
		{
			a[i] = sc.nextInt();
		}
System.out.println(Arrays.toString(bubbleSort(a)));
	}
	public static int[] bubbleSort(int [] a)
	{
		for(int i=0; i<=a.length-1; i++)//[12,78,4,48,98]=the first value can be camparing to the another value if the value is greater than the campare value
		{
			for(int j=0; j<=a.length-1; j++)// than it will swap example 12>78 no,12>4 yes it will swap
			{
				if(a[i]>=a[j])//12<78,no  12<4 yes
				{
					int temp=a[i];//12
						a[i]=a[j];//4
						a[j]=temp;//12
				}
			}
		}
		return a;
}
}
