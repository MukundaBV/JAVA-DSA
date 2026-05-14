import java.util.*;
public class starting3
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the name of the student: ");
        String name = sc.nextLine();
        System.out.print("enter the mark1: ");
        int mark1 = sc.nextInt();
        System.out.print("enter the mark2: ");
        int mark2 = sc.nextInt();
        System.out.print("enter the mark3: ");
        int mark3 = sc.nextInt();
        int total = mark1+mark2+mark3;
        double average = total/3.0;
        
        System.out.println("displaying the rsults with name of the student: ");
        System.out.println("name of the student is : "+name);
        System.out.println("total marks of the student is : "+total);
        System.out.println("average marks of the student is : "+average);

        if (average>=85)
        {
            System.out.print("A grade");
        }
        else if (average>=70)
        {
            System.out.print("B grade");
        }
        else if (average>=50)
        {
            System.out.print("C grade");
        }
        else
        {
            System.out.print("the student is fail");
        }
        sc.close();
    }
}
