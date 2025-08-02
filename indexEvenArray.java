import java.util.Scanner;
class indexEvenArray 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of array");
		int [] a = new int[sc.nextInt()];
		System.out.println("enter the elements one by one");
		for(int i=0; i<=a.length-1; i++)
		{
			a[i] = sc.nextInt();
		}
		printEvenElements(a);
	}
		public static void printEvenElements(int[] a)
		{
		for(int i=0; i<=a.length-1; i++)
		{
			if(i%2==0)
			{
				System.out.println(a[i]);
			}
		}
	}
}
