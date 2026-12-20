public class Book {
    private String title;
    private String author;
    private boolean available;
    private int pages;
    private static int numbofbooks =0;

    //classes
    public Book() {
        numbofbooks++;
    }
    public Book(String title,String author,boolean available, int pages) {
        this.title=title;
        this.author=author;
        this.available=available;
        this.pages=pages;
        numbofbooks++;
    }

    //setters and getters
    public String getTitle() {return title;}
    public void setTitle(String title) {this.title = title;}

    public String getAuthor() {return author;}
    public void setAuthor(String author) {this.author = author;}

    public boolean isAvailable() {return available;}
    public void setAvailable(boolean available) {this.available = available;}

    public int getPages() {return pages;}
    public void setPages(int pages) {
        if (pages > 0) {                  // валидация
            this.pages = pages;
        } else {
            System.out.println("Are you dumb? Pages cant be negative");
        }
    }

    //methods
    public int daystoread(int pagesday) {
        int days = pages / pagesday;
        if (pages % pagesday != 0) {days++;}
        return days;
    }
    public void borrow() {
        if (available) {
            System.out.println("You can take it");
            available=false;
        } else {
            System.out.println("Wait until someone returns it");
        }
    }
    public static int getbooknumb() {
        return numbofbooks;
    }
}