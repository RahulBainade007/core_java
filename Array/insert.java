package Array;
import java.util.Scanner;

public class insert
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int size = sc.nextInt();
        int arr[] = new int[size];

        for(int i = 0; i < size; i++)
        {
            arr[i] = sc.nextInt();
        }

        int element = sc.nextInt();
        int index = sc.nextInt();

        int[] result = isertAtGivenIndex(arr, element, index);

        for(int e : result)
        {
            IO.print(e + " ");
        }
    }

    public static int[] isertAtGivenIndex(int[] a, int element, int index)
    {
        int[] newArray = new int[a.length + 1];

        for(int i = 0; i < index; i++)
        {
            newArray[i] = a[i];
        }

        newArray[index] = element;

        for(int i = index + 1; i < newArray.length; i++)
        {
            newArray[i] = a[i - 1];
        }

        return newArray;
    }
}