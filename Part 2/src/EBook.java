class EBook extends Book {
    EBook(String title) {
        super(title);
    }

    @Override
    void read() {
        System.out.println("Reading on screen: " + title);
    }
}