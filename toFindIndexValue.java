import java.util.Scanner;
class toFindIndexValue 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the array size");
		int[] a = new int [sc.nextInt()];
		System.out.println("enter the values");
		for(int i=0; i<=a.length-1; i++)
		{
			a[i] = sc.nextInt();
		}
	System.out.println("enter the element");
	int element = sc.nextInt();
	System.out.println(search(a,element));
	}
	public static int search(int[] a,int element)
	{
		for(int i=0; i<=a.length-1; i++)
		{
			if(a[i]==element)
			{
				return i;
			}
		}
		
return -1;

	}
}
