import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=====BOOK=====");
        Book book1=new Book("Les Miserables", "Victor Hugo", true, 1500);
        Book book2 = new Book();                                            // пустой конструктор
        book2.setTitle("Sherlock Holmes");
        book2.setAuthor("Arthur Conan Doyle");
        book2.setPages(300);
        book2.setAvailable(false);
        Book book3 = new Book("Hamlet", "William Shakespeare", true, 250);

        System.out.println("Before "+book2.getTitle()+" had "+book2.getPages());
        book2.setPages(320);
        System.out.println("After "+book2.getTitle()+" has "+book2.getPages());

        book1.setPages(-6);

        System.out.println("Days to read "+ book1.getPages()+" : "+book1.daystoread(50));
        book1.borrow();
        book1.borrow();
        book2.borrow();

        System.out.println("====Reader====");

        Customer customer1=new Customer();
        System.out.println("Enter your name: ");
        customer1.setNameofcust(scanner.nextLine());
        System.out.println("Enter your age: ");
        customer1.setAge(scanner.nextInt());
        System.out.println("Enter balance: ");
        customer1.setBalance(scanner.nextInt());
        System.out.println("Do you have debt true/false? ");
        customer1.setDebt(scanner.nextBoolean());

        System.out.println("Customer: "+customer1.getNameofcust()+", "+customer1.getAge()+" years old, "+"has "+customer1.getBalance()+" on balance, "+" debt: "+customer1.hasDebt());
        System.out.println("Can borrow: "+customer1.canBorrow());
        customer1.fine(1000);
        System.out.println("After paying fine:"+customer1.getBalance()+", you can take book:"+customer1.canBorrow());

        System.out.println("====Librarian====");
        Librarian librarian1=new Librarian("Marat",140000,8);
        Librarian librarian2=new Librarian();
        librarian2.setNameoflibrarian("Samat");
        librarian2.setSalary(155000);
        librarian2.setExperienceyears(8);
        System.out.println(librarian1.getNameoflibrarian()+" : "+librarian1.levelofexpe());
        System.out.println(librarian2.getNameoflibrarian()+" : "+librarian2.levelofexpe());
        librarian1.raisesalary(10);

        System.out.println("====All books====");
        Book[] books={book1,book2,book3};
        for(int i=0;i<3;i++){
            System.out.println("Book name: "+books[i].getTitle()+", author: "+books[i].getAuthor()+", pages: "+books[i].getPages()+", available:"+books[i].isAvailable());
        }

        System.out.println("====Statistic=====");
        System.out.println("Number of books: "+Book.getbooknumb());
        System.out.println("Number of librarian:"+Librarian.getNumboflibrarian());
    }
}