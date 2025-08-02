import java.util.Scanner;
class copyArrayReverseWithOutUsingToStringMethod 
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
		System.out.println(copy(a));
		
	}
	public static int[] copy(int[] a)
	{
		String ans = (;
		int[] b= new int[a.length];
		for(int i=0; i<=b.length-1; i++)
		{
		  b[i]=ans+a[i];
		  );
		}
		return b;
		for(int i=b.length-1; i>=0; i--)
		{
			System.out.println(b[i]);
		}
		
	}
}