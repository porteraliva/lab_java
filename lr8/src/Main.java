//Необходимо в каждом классе из лабораторной работы № 7 реализовать по 4 перегруженных метода

public class Main
{
    static void PrintedEdition(String Book, Integer number, Integer numberb)
    {
        System.out.println("Number of " + Book + "\n" + number);
        System.out.println("Sold books \n" + numberb);
    }
    static String PrintedEdition(String Journals)
    {
        System.out.println("Number of "+ Journals);
        return null;
    }
    static void PrintedEdition(Integer number)
    {
        System.out.println(number);
    }
    static int PrintedEdition(Integer number, Integer numberj)
    {
        System.out.println("Sold journals \n" + numberj);
        System.out.println();
        return 0;
    }
    public static void main(String[] args)
    {
        Integer number = 500;
        Integer numberb = 400;
        Integer numberj = 100;
        String Book = "books";
        String Journals = "journals";

        PrintedEdition(Book, number, numberb);
        PrintedEdition(Journals);
        PrintedEdition(number);
        PrintedEdition(number, numberj);
    }
}
