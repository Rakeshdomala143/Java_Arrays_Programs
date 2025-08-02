import java.util.Scanner;
class Reverse 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number");
		int n = sc.nextInt();
		int sort=0;
		while(n>0)
		{
			int lastDigit=n%10;
			sort = sort*10+lastDigit;
			n=n/10;
	}
	System.out.println(sort);
}
}
