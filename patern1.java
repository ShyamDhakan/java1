class patern1
{
    public static void main(String args[])
    {
        for(int i = 1; i <= 4; i++)
        {
            System.out.print("1");

            for(int j = 1; j <= i - 1; j++)
            {
                System.out.print("0");
            }

            System.out.println("1");
        }
    }
}