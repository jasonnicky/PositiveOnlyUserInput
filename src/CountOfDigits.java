import java.util.Scanner;

public class CountOfDigits
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number to count the no. of digits it has: ");
        int input = sc.nextInt();

        int temp = input;
        int count = 0;

        while(temp > 0)
        {
            temp /= 10;
            count++;
        }

        System.out.println("The no. of digits in the number are :"+count);
    }
}
