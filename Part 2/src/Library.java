class Library {
    private Shelf shelf = new Shelf(); // композиция
    private Reader reader;             // агрегация

    Library(Reader reader) {
        this.reader = reader;
    }

    void showInfo() {
        shelf.show();
        System.out.println("Reader: " + reader.name);
    }
}