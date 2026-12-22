import java.util.Scanner;

public class top3values
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        int max1 = Integer.MIN_VALUE;
        int max2 = Integer.MIN_VALUE;
        int max3 = Integer.MIN_VALUE;

        System.out.println("Enter 10 numbers:");

        for (int i = 1; i <= 10; i++)
        {
            int n = sc.nextInt();

            if (n > max1)
            {
                max3 = max2;
                max2 = max1;
                max1 = n;
            }
            else if (n > max2)
            {
                max3 = max2;
                max2 = n;
            }
            else if (n > max3)
            {
                max3 = n;
            }
        }

        System.out.println("Maximum 1 = " + max1);
        System.out.println("Maximum 2 = " + max2);
        System.out.println("Maximum 3 = " + max3);   
    }
}