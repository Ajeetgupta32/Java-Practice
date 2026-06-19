package Class_11;
class Book{
    String name;
    int pages;
    int year;
    Book(String name, int pages, int year) {
        this.name = name;
        this.pages = pages;
        this.year = year;
    }
    public void bookDetails() {
        System.out.println(this.name + " " + this.pages + " " + this.year);

    }
}


public class Program_2 {
    public static void main(String[] args) {
        Book book1 = new Book("Book 1", 500, 2015);
        book1.bookDetails();
    }
}
