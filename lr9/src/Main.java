//Напишите программу, которая в последовательности натуральных чисел определяет количество чисел, 
// кратных 6 и 4 одновременно. Программа получает на вход количество чисел в последовательности, а затем сами числа. 
// Количество чисел не превышает 1000. Введенные числа по модулю не превышают 30000. 
// Программа должна вывести одно число: количество чисел, кратных 6 и 4.


import java.util.Scanner;

public class Main
{
    interface Printable
    {
        void print(String s);

    }

    private static void Method(int a, int[] array)
    {
        int counter = 0;

        for (int i = 0; i < a; i++)
        {
            if (array[i] % 4 == 0 && array[i] % 6 == 0) {
                counter++;
            }
        }
        System.out.println(counter);
    }

    private static Scanner in = new Scanner(System.in);

    public static void main(String[] args)
    {

        System.out.print("Enter size ");
        int a = Math.abs(in.nextInt());
        int[] array = new int[a];
        for (int i = 0; i < a; i++)
        {
            Printable printer = s-> System.out.println(s);
            printer.print("Enter number ");
            array[i] = in.nextInt();
        }
        Method(a, array);
        in.close();
    }
}
