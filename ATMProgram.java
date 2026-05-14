import java.util.*;

public class ATMProgram
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        double balance = 1000.0;
        int choice;

        while(true)
        {
            System.out.println("\n------ ATM MENU ------");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            if(choice == 1)
            {
                System.out.println("Current balance is: " + balance);
            }

            else if(choice == 2)
            {
                System.out.print("Enter amount to deposit: ");
                double deposit = sc.nextDouble();

                balance = balance + deposit;

                System.out.println("Deposit successful");
                System.out.println("Updated balance is: " + balance);
            }

            else if(choice == 3)
            {
                System.out.print("Enter amount to withdraw: ");
                double withdraw = sc.nextDouble();

                if(withdraw <= balance)
                {
                    balance = balance - withdraw;

                    System.out.println("Withdrawal successful");
                    System.out.println("Updated balance is: " + balance);
                }
                else
                {
                    System.out.println("Insufficient balance");
                }
            }

            else if(choice == 4)
            {
                System.out.println("Thank you for using ATM");
                break;
            }

            else
            {
                System.out.println("Invalid choice");
            }
        }

        sc.close();
    }
}