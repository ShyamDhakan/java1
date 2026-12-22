public class oddhundred
{
	public static void main(String args[])
	{
		int count=0;
		for (int i=1; i<=100; i+=2)
		{
			System.out.print(i+" ");
			count++;
			if (count%10==0)System.out.println();
		}
	}
}