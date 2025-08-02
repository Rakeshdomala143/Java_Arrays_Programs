import java.util.Scanner;
class countElementsNonRepated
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
		System.out.println(countingElementsNonRepeted(a));
	}
		public static int countingElementsNonRepeted(int [] a)
		{
			int count =0;
			for(int i=0; i<=a.length-1; i++)
			{
				boolean isprevElement=false;
				for(int j=0; j<=i-1; j++)//target elemt should campare to the previous element we put a i-1
				{
					if(a[i]==a[j])
					{
						isprevElement=true;
						break;
					}
				}
				if(isprevElement==false)
				{
					count++;
				}
			}
			return count;
}
}
