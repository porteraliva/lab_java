import java.util.Scanner;
public class GuessANumber {
    public static void main(String[] args) {
        int Unknown, Num, Try = 0;
        Scanner in = new Scanner(System.in);
        System.out.println("ЗАДАЧА: Угадать число (от 0 до 10).");
        Unknown = (int)(Math.random() * 10);
        do {
            Try++;
            System.out.print("Введите ваше число: ");
            Num = in.nextInt();
            if (Num > 10)
                Try = 0;
            if (Num > Unknown)
                System.out.println("Моё число меньше.");
            else if (Num < Unknown) System.out.println("Моё число больше.");
            else System.out.println("Вы угадали!");
        } while (Num != Unknown);
        System.out.println("Количество попыток: " + Try);
    }
}
