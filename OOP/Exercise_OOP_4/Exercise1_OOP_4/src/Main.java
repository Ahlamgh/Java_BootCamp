import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int option;
        int quantity;
        ArrayList<Book> books = new ArrayList<Book>();
        ArrayList<Movie> movies = new ArrayList<Movie>();
        try {
            do {
                System.out.println("\nWelcome To store(Book and Movie) ");
                System.out.println("1- add Items ");
                System.out.println("2- calculate bills");
                System.out.println("3- Exit");

                System.out.print("enter your option: ");
                option = input.nextInt();


                switch (option) {
                    case 1:
                        addItem(input, books, movies);
                        //System.out.print("enter book quantity: ");
                        //quantity = input.nextInt();
                        break;
                    case 2:
                        totalPrice(input, books, movies);
                        //System.out.print("enter movie quantity: ");
                        //quantity = input.nextInt();
                        break;
                    case 3:
                        System.out.println("goodBye");
                        break;
                    default:
                        System.out.println("invalid option");
                }
            } while (option != 3);
        }catch (InputMismatchException e) {
            System.out.println("should be numbers");}
        catch (Exception e){
            System.out.println(e.getMessage());
        }

    }// main

    public static void addItem(Scanner input,ArrayList<Book> books, ArrayList<Movie> movies ) throws Exception{
        int choice;
        Book newBook ;
        Movie newMovie;
        do {
            System.out.println("\nyou want add : ");
            System.out.println("1- Book");
            System.out.println("2- Movie");
            System.out.println("3- Exit");
            System.out.print("enter your option: ");
            choice = input.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("enter book name : ");
                    String name = input.nextLine();
                    input.next();
                    System.out.print("enter book author : ");
                    String auth = input.nextLine();
                    input.next();
                    System.out.print("enter book price : ");
                    double price=input.nextDouble();
                    if(price <= 0)
                        throw new Exception("number should be >0");

                    newBook = new Book(name,price,auth);
                    books.add(newBook);
                    break;
                case 2:
                    System.out.print("enter movie name : ");
                    String nameM = input.nextLine();
                    System.out.print("enter movie director : ");
                    String director = input.nextLine();
                    System.out.print("enter movie price : ");
                    double priceM = input.nextDouble();
                    if(priceM <= 0)
                        throw new Exception("number should be >0");
                    newMovie= new Movie(nameM,priceM,director);
                    movies.add(newMovie);
                    break;
                case 3:
                    System.out.println("goodBye");
                    break;
                default:
                    System.out.println("invalid option");
            }
    } while (choice != 3);

    }// addItem

    public static void totalPrice(Scanner input,ArrayList<Book> books, ArrayList<Movie> movies ) {
        int choice;
        int sumBook = 0;
        int sumMovie = 0;
        int sumBookDis = 0;
        int sumMovieDis = 0;
        do {
            System.out.println("\nyou want print : ");
            System.out.println("1- the Total price Before Discount: ");
            System.out.println("2- the Total price After Discount: ");
            System.out.println("3- Exit");
            System.out.print("enter your option: ");
            choice = input.nextInt();
            switch (choice) {
                case 1:
                    sumBook = 0;
                    sumMovie = 0;
                    if (!books.isEmpty() && books.size() > 0) {
                        System.out.println("the Total price After Discount for Books: ");
                        for (Book b : books)
                            sumBook += b.getPrice();
                        System.out.print(" the total price of " + books.size() + " books is " + sumBook);
                    }
                    if (!movies.isEmpty() && movies.size() > 0) {
                        System.out.println("the Total price After Discount for Movies: ");
                        for (Movie m : movies)
                            sumMovie += m.getPrice();
                        System.out.print(" the total price of " + movies.size() + " movies is " + sumMovie);
                    }
                    break;
                case 2:
                    sumMovieDis = 0;
                    sumBookDis = 0;
                    if (!books.isEmpty() && books.size() > 0) {
                        System.out.println("the Total price Before Discount(30%) for Books: ");
                        for (Book b : books)
                            sumBookDis += b.getDiscount();
                        System.out.print(" the total price of " + books.size() + " books is " + sumBookDis);
                    }
                    if (!movies.isEmpty() && movies.size() > 0) {
                        System.out.println("the Total price Before Discount(40%) for Movies: ");
                        for (Movie m : movies)
                            sumMovieDis += m.getDiscount();
                        System.out.print(" the total price of " + movies.size() + " movies is " + sumMovieDis);
                    }
                    break;
                case 3:
                    System.out.println("goodBye");
                    break;
                default:
                    System.out.println("invalid option");
            }

        } while (choice != 3) ;
    }//bill

}