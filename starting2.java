public class starting2 
{
    public static void main(String args[])
    {
        // Find the maximum element in an array
        int[] arr = {10,50,60,20,100,70};
        int max = arr[0];
        for(int i=1; i<arr.length; i++){
            if(arr[i]>max){
                max = arr[i];
            }
        }
        // Print the maximum element
        System.out.println("Maximum element in the array is: " + max);
    }
}
