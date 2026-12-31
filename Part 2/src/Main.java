public class Main {
    public static void main(String[] args) {
        System.out.println("--- Inheritance ---");
        Book book = new Book("Abai Zholy");
        EBook ebook = new EBook("Java Basics");
        book.read();
        ebook.read();

        System.out.println("--- Composition and Aggregation ---");
        Reader reader = new Reader("Aruzhan");
        Library library = new Library(reader);
        library.showInfo();

        library = null; // библиотеки больше нет
        System.out.println("Reader still exists: " + reader.name);
    }
}