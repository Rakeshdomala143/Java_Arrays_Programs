import java.util.Scanner;
class PatternSquare1To0 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the row size");
		int rows = sc.nextInt();
		System.out.println("enter the columns");
		int cols = sc.nextInt();
		rows = 5;
		cols = 4;
		for(int i=1; i<=rows; i++)
		{
			int num = (i%2==0)? 0 : 1;
			for(int j=1; j<=cols; j++)
			{
				
			System.out.print(num+ " ");
			num=1-num;
			}
			System.out.println();
			}
		}
	}

