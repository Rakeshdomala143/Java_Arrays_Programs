import java.util.Scanner;
class digits 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner (System.in);
		System.out.println("enter the number");
		int n = sc.nextInt();
		int pro=1;
		int temp=n;
		while(n>0)
		{
			int lastDigit=n%10;//326728,32672=2,3267=7,326==6
			if(lastDigit!=7)//8!=7,2!=7,7!=7,
			{
				System.out.println(lastDigit);//8,2
			
			//5
			}
			else if(lastDigit==7)//7==7
			{
				System.out.println(-1);
				break;//-1
			}
	
			n=n/10;//32672,3267,326
			pro=pro*lastDigit;	
		}
		System.out.println("product number left-side:"  +pro);
		System.out.println(temp);
		
		
}
}
