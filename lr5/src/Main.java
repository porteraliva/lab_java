//поменять местами максимальный и минимальный элементы массива
//ввывести измененный масссив на экран
import java.util.Scanner;
public class Main
{
    private static Scanner in = new Scanner(System.in);
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter size of array ");
        int size = in.nextInt();
        int array[] = new int[size];
        for (int i = 0; i < array.length; i++) {
            System.out.print("Insert array elements: ");
            array[i] = input.nextInt();
        }
        int min = 0, max = 0;
        System.out.println("Your array - ");
        for (int i = 0; i < array.length; i++) {
            System.out.print(" " + array[i]);
            if (array[min] > array[i])
                min = i;

            if (array[max] < array[i])
                max = i;
        }
        size = array[min];
        array[min] = array[max];
        array[max] = size;

        System.out.println("\nYour array - ");
        for (int i = 0; i < array.length; i++)
        {
            System.out.print (" " + array[i]);
        }
    }
}