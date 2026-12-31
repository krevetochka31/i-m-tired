class Shelf {
    Book[] books = { new Book("Abai Zholy"), new Book("Java Basics") };

    void show() {
        for (Book book : books) {
            System.out.println("On shelf: " + book.title);
        }
    }
}