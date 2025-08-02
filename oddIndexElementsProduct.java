import java.util.Scanner;
class oddIndexElementsProduct 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the array size");
		int [] a = new int[sc.nextInt()];
		System.out.println("enter the values one by one");
		for(int i=0; i<=a.length-1; i++)
		{
			a[i] = sc.nextInt();
		}
     System.out.println(oddDigitsSum(a));  
	}
	public static int oddDigitsSum(int[] a)
	{
		int sum=0;
		for(int i=0; i<=a.length-1; i++)
		{
			if(a[i]%2==1)
			{
				sum=sum+a[i];
			}
		}
		return sum;
		}

	}

