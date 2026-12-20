import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Book book = new Book("Les Miserables", "Victor Hugo", 1500, true,600);
        Customer customer=new Customer("Alibek", 67, false, 500);
        Librarian librarian=new Librarian("Marat",160000,8);

        System.out.println(customer.canBorrow());
        customer.fine(1000);

        book.borrow();
        System.out.println(book.daystoread(150));

        System.out.println(librarian.getExperienceyears());
        librarian.raisesalary(10);

        System.out.println(librarian.getNumboflibrarian());
        System.out.println(book.getbooknumb());
    }
}