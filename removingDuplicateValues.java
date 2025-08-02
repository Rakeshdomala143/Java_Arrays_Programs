import java.util.Scanner;
import java.util.Arrays;
class removingDuplicateValues
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the array size");
		int[] a = new int[sc.nextInt()];
		System.out.println("enter the elements one by one");
		for(int i=0; i<=a.length-1; i++)
		{
			a[i]=sc.nextInt();
		}
		
		System.out.println(Arrays.toString(removingDuplicateValues(a,count(a))));
	}
	public static int[] removingDuplicateValues(int [] a,int count)
	{
		int [] b = new int[count];
		int index=0;
		for(int i=0; i<=a.length-1; i++)
		{
			boolean isprevElement = false;
			for(int j=0; j<=i-1; j++)
			{
				isprevElement = true;
				break;
			}
			if(isprevElement == false)
			{
				b[index]=a[i];
				index++;
			}
		}
		return b;
	}
	public static int count(int [] a)
	{
		int count = 0;
		for(int i=0; i<=a.length-1; i++)
		{
			boolean isprevElement = false;
			for(int j=0; j<=i-1; j++)
			{
				if(a[i]==a[j])
				{
				isprevElement = true;
				break;
				}
			if(isprevElement==false)
			{
				count++;
			}
			}
		return count;
	}
	}

}

