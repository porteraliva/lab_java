//Базовый класс - печатные издания. Производные - книги и журналы.
//Создать класс Книжный Магазин, который может содержать оба вида объектов.
//Предусмотреть метод подсчета отдельно книг и журналов

public class Main {
    public static void main(String[] args) {
        BookShop bookShop = new BookShop();
        bookShop.Message();
    }
}
class PrintedEditions
{
    int Number;
    public Integer getNumber()
    {
        return Number;
    }
    public PrintedEditions(Integer number){
        this.Number = number;
    }
    public void displayInfo(){
        System.out.println("\nAll printed editions " + getNumber());
    }
}
class Book extends PrintedEditions {
    public Book(Integer number){
        super(number);
    }
    @Override
    public void displayInfo(){
        System.out.printf("\nNumber of book in BookShop " + getNumber());
    }
}

class Journals extends PrintedEditions {
    public Journals(Integer number){
        super(number);
    }
    @Override
    public void displayInfo(){
        System.out.printf("\nNumber of journals in BookShop " + getNumber());
    }
}

class BookShop
{
    public void Message()
    {
        Book book = new Book(200);
        Journals journals = new Journals(150);
        PrintedEditions printedEditions = new PrintedEditions(350);
        if (book instanceof PrintedEditions){
            book.displayInfo();
        }
        if (journals instanceof PrintedEditions){
            journals.displayInfo();
        }
        if ( printedEditions instanceof PrintedEditions ){
            printedEditions.displayInfo();
        }
    }
}
