import java.util.Scanner;
class frequencyElement 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the array size");
		int [] a = new int[sc.nextInt()];
		System.out.println("enter the element one by one");
		for(int i=0; i<=a.length-1; i++)
		{
			a[i] = sc.nextInt();
		}
count1(a);
	}
	public static void count1(int[] a)
	{
		for(int i=0; i<=a.length-1; i++)
		{
			boolean isElementPrev=false;
			for(int j=0; j<=i-1; j++)
			{
				isElementPrev=true;
				break;
			}
			if(isElementPrev==false)
			{
				System.out.println(a[i]+"is present"+count(a,a[i])+"times");
			}
		}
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


