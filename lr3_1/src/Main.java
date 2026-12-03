// цикл for

public class Main {

    public static void main(String[] args)
    {
        int S = 0;

        for (int i = 1; i <= 20; i++)
        {
            S += Math.pow(i,3) * 5.3;
        }
        System.out.println(S);
    }
}