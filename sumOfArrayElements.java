import java.util.Scanner;
class sumOfArrayElements 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the size of an array");
		int[] a = new int[sc.nextInt()];
		System.out.println("enter the number one by one");
		for(int i=0; i<=a.length-1; i++)
		{
			a[i] = sc.nextInt();
		}
 System.out.println(sumOfElements(a));
	}
		public static int sumOfElements(int[] a)
		{
			int sum = 0;
			for(int i=0; i<=a.length-1; i++)
			{
				if(a[i]%2==0)
				{
				sum = sum+a[i];
				}
			}
			return sum;
		}

	}

