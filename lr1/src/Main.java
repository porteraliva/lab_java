//определить время падения камня на поверхность земли с высоты h
import java.util.Scanner;

public class Main {

    private static Scanner in = new Scanner (System.in);

    public static void main(String[] args)
    {
        double h = in.nextDouble();
        System.out.println("the drop height " + h + (" m."));
        double t = Math.sqrt((2*h)/9.8);
        String result = String.format ("%.3f",t);
        System.out.println(("stone fall time is "+ result + (" sec.")));
    }
}