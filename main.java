import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArrayList<Book> books = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        books.add(new Book("Java Basics"));
        books.add(new Book("Data Structures"));

        System.out.println("Library Management System");
        System.out.println("1. View Books");

        int choice = sc.nextInt();

        if (choice == 1) {
            for (Book b : books) {
                System.out.println(b.title + " - Available");
            }
        }
    }
}
