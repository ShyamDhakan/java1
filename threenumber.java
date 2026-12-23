import java.util.Scanner;
import java.util.Arrays;
	class threenumber
	{
		public static void main(String args[])
		{
			Scanner sc = new Scanner(System.in);
			int array[]= new int [5];
        for (int a=0; a<5;a++)
		{
			array [a] = sc.nextInt();
		}
		Arrays.sort(array);
		System.out.println("small number "+array[0]);
		System.out.println("big number "+array[4]);
		
		sc.close();
		}
	}