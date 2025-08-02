/*
leader elements
a[7,97,25,5,17,6]=7>97 n0,97>25 yes 25>5 yes 5>7 no 17>6 yes and the last element can be printed also
97,25,17,6
*/
import java.util.Scanner;
class leaderElement 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the array size");
		int [] a= new int[sc.nextInt()];
		System.out.println("enter the elements one by one");
		for(int i=0; i<=a.length-1; i++)
		{
			a[i]=sc.nextInt();
		}
leaderElement(a);
	}
	public static void leaderElement(int[]a)
	{
		for(int i=0; i<=a.length-1; i++)
		{
			boolean isLeadElement=false;
			for(int j=i+1; j<=a.length-1; j++)//a[7,97,25,5,17,6]
			{                          //index=   0 1   2 3  4  5
				if(a[i]>=a[j])        //           i j
				{                                     //j=i+1=1
					isLeadElement=true;
						break;
				}
			}
			if(isLeadElement)
			{
				System.out.println(a[i]);
			}
		}
	}




}
