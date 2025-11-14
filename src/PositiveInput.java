import java.util.Scanner;

public class PositiveInput
{
    public int userInput(Scanner sc)
    {
        int input; // taking user input

        while(true)
        {
            input = sc.nextInt(); // taking int input
            // checking if POSITIVE or NON-POSITIVE Integer is given as input
            if(input <= 0)
            {
                System.out.printf("The number %d, which was given as input is NON-POSITIVE. " +
                        "\nPlease Enter a POSITIVE(+ve) Integer value: ",input);
            }
            else
            {
                System.out.print("Voila! The given user input is POSITIVE!!");
                break;
            }
        }
        return input;
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        // creating the obj of the class
        PositiveInput pi = new PositiveInput();
        System.out.print("Please enter a number: ");

        int result = pi.userInput(sc); // calling the method in main method
    }
}