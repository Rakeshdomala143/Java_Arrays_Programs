import java.util.Scanner;
class Even1 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number");
		String res = (n%2==0)?"even":"odd";
		System.out.println(res);
	}
}
