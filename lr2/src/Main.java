//Вводится трехзначное число. Определить кратна ли трем сумма его цифр
import java.util.Scanner;
public class Main
{
    private static Scanner in = new Scanner (System.in);

        public static void main(String[] args) {
            int number = in.nextInt();
            System.out.println("Number " + number);

            int sum = 0;
            while (number != 0) {
                sum += number % 10;
                number /= 10;

            }
            System.out.println("Sum " + sum);

            if (sum %3 == 0) {
                System.out.println("Sum is a multiple of 3");
            }
            else if(sum != 0){
                System.out.println("Sum is not a multiple of 3");
            }
        }
}