
public class twosum
{
public static void main(String[] args)
{
    int[] num = {2,3,5,9,10};
    int target = 11;
    for(int i=0;i<num.length;i++)
    {
        for(int j=i+1;j<num.length;j++)
        {
            if(num[i]+num[j]==target)
            {
                System.out.println("first number is = " + num[i]);
                System.out.println("Second number is = " + num[j]);
                System.out.println("first index is: " + i);
                System.out.println("second index is: " + j);
                return ;
            }
        }
    }
    System.out.print("no solutins is found");



}
}