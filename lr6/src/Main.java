//Найти номер максимального элемента в i-столбце
import java.util.Scanner;

public class Main
{
    private static Scanner in = new Scanner (System.in);
    public static void main(String[] args)
    {
        System.out.print("Enter width of array ");
        int line = in.nextInt();
        System.out.print("Enter height of array ");
        int column = in.nextInt();
        int [][] array = new int [line] [column];

        for(int i = 0; i < line; i++)
        {
            for(int j = 0; j < column; j++)
            {
                array [i] [j] = (int) (Math.random() * 100);
            }
        }
        System.out.println("\nARRAY");
        for (int i = 0; i < line; i++)
        {
            for (int j = 0; j < column; j++)
            {
                System.out.print(array [i] [j] + "\t");
            }
            System.out.println("\n");
        }
        System.out.print("Choose one column of array: ");
        int choise = in.nextInt();
        choise--;
        int max = array[0][choise];
        for(int i = 0; i < line; i++)
        {
            System.out.println(array[i][choise]);
            if(max<array[i][choise])
            {
                max=array[i][choise];
            }
        }
        System.out.print("Max element of your column is "+ max);
    }
}