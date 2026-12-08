import java.util.ArrayList;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Store store = new Store();
        User user = registerUser(input,store);

        int option = 0;
        do {
            System.out.println("\n===== Online Media Store =====");
            System.out.println("1. Add Media");
            System.out.println("2. Display All Media");
            System.out.println("3. Search Book");
            System.out.println("4. Add to Cart");
            System.out.println("5. Remove from Cart");
            System.out.println("6. Display Shopping Cart");
            System.out.println("7. Checkout");
            System.out.println("8. Add Review for A Book");
            System.out.println("9. Display Purchased Media");
            System.out.println("10. Restock Book");
            System.out.println("11. Recommend Similar Movies");
            System.out.println("12. Generate Playlist");
            System.out.println("13. Exit");

            try {
                System.out.print("Enter your option: ");
                option = Integer.parseInt(input.nextLine());

                switch (option) {
                    case 1:
                        addMedia(input,store);
                        break;
                    case 2:
                        store.displayMedias();
                        break;
                    case 3:
                        searchBook(input,store);
                        break;
                    case 4:
                        user.addToCart(selectMedia(input,store,null));
                        break;
                    case 5:
                        user.removeFromCart(selectMedia(input,store,user.getShoppingCartMedia()));
                        break;
                    case 6:
                        displayList(user.getShoppingCartMedia());
                        break;
                    case 7:
                        user.checkout();
                        break;
                    case 8:
                        addReview(input,store,user);
                        break;
                    case 9:
                        displayList(user.getPurchaseMediaList());
                        break;
                    case 10:
                        restockBook(input,store);
                        break;
                    case 11:
                        recommendMovies(input,store);
                        break;
                    case 12:
                        generatePlaylist(input,store);
                        break;
                    case 13:
                        System.out.println("Goodbye");
                        break;
                    default:
                        System.out.println("Invalid option");
                }

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }

        } while (option != 13);
    }

    public static User registerUser(Scanner input,Store store) {
        User newUser;
        while (true) {
            try {
                System.out.print("Enter username: ");
                String username = input.nextLine();
                System.out.print("Enter email: ");
                String email = input.nextLine();
                newUser = new User(username, email);
                store.addUser(newUser);
                //user = newUser;
                System.out.println("Registration successful");
                break;
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
        return newUser;
    }//end register

    public static void addMedia(Scanner input, Store store) throws Exception{
        System.out.println("1. Book");
        System.out.println("2. Novel");
        System.out.println("3. Academic Book");
        System.out.println("4. Movie");
        System.out.println("5. Music");
        System.out.print("Select media type: ");
        int type = Integer.parseInt(input.nextLine());

        if (type < 1 || type > 5)
            throw new Exception("Invalid media type");

        System.out.print("Enter title: ");
        String title = input.nextLine();
        System.out.print("Enter auteur: ");
        String auteur = input.nextLine();
        System.out.print("Enter ISBN: ");
        String ISBN = input.nextLine();
        System.out.print("Enter price: ");
        double price = Double.parseDouble(input.nextLine());

        Media media;

        //books:
        int stock = 0;
        if (type >= 1 && type <= 3) {
            System.out.print("Enter stock: ");
            stock = Integer.parseInt(input.nextLine());
        }

        switch (type) {
            case 1:
                Book book = new Book(title, auteur, ISBN, price, stock);
                store.addMedia(book);
                break;
            case 2:
                System.out.print("Enter genre: ");
                String genre = input.nextLine();
                Novel novel = new Novel(title, auteur, ISBN, price, stock, genre);
                store.addMedia(novel);
                break;
            case 3:
                System.out.print("Enter subject: ");
                String subject = input.nextLine();
                AcademicBook academicBook = new AcademicBook(title, auteur, ISBN, price, stock, subject);
                store.addMedia(academicBook);
                break;
            case 4:
                System.out.print("Enter duration: ");
                int duration = Integer.parseInt(input.nextLine());
                Movie movie= new Movie(title, auteur, ISBN, price, duration);
                store.addMedia(movie);
                break;
            case 5:
                System.out.print("Enter artist: ");
                String artist = input.nextLine();
                Music music = new Music(title, auteur, ISBN, price, artist);
                store.addMedia(music);
                break;
            default:
                throw new Exception("Invalid type");
        }
        System.out.println("Media added successfully");
    } // add Media

    public static Media selectMedia(Scanner input, Store store, ArrayList<Media> mediasCart) throws Exception{
        ArrayList<Media> medias;
        if( null == mediasCart) {
            medias = store.getMediaList();
        }else {
            medias = mediasCart;
        }
        if (medias.isEmpty())
            throw new Exception("No available media");
        
        if( null == mediasCart){
            store.displayMedias();
        }else{
            int j =1;
            for(Media media : mediasCart) {
                System.out.print(j+ ". ");
                System.out.println(media);
                j++;
            }
        }


        System.out.print("Select media number: ");
        int index = Integer.parseInt(input.nextLine()) - 1;
        if (index < 0 || index >= medias.size())
            throw new Exception("Invalid media number");
        return medias.get(index);
    }// select Media

    public static void searchBook(Scanner input, Store store) throws Exception{
        System.out.print("Enter book title: ");
        String title = input.nextLine();
        Book book = store.searchBook(title);
        if (book != null)
            System.out.println(book);
        else
            System.out.println("Book not found");
    }//serach book

    public static void displayList(ArrayList<Media> medialist) {
        if (medialist.isEmpty()) {
            System.out.println("List is empty");
            return;
        }
        double total = 0;
        for (Media media : medialist) {
            System.out.println(media);
            total += media.getPrice();
        }
        System.out.println("Total price: " + total);
    }//display

    public static void addReview(Scanner input, Store store, User user) throws Exception{
        Media media = selectMedia(input, store,null);
        if (!(media instanceof Book))
            throw new Exception("Only books can be reviewed");

        if (!user.getPurchaseMediaList().contains(media))
            throw new Exception("You must purchase the book first");

        Book book = (Book) media;
        System.out.print("Enter rating (1-5): ");
        int rating = Integer.parseInt(input.nextLine());
        System.out.print("Enter comment: ");
        String comment = input.nextLine();

        Review review = new Review(user.getUserName(), rating, comment);
        book.addReview(review);
        System.out.println("Review added successfully");
        System.out.println("Average rating: " + book.getAvrageRating());
        System.out.println("Media type: " + book.getMediaType());
    }// add Review

    public static void restockBook(Scanner input, Store store) throws Exception{
        Media media = selectMedia(input,store,null);
        if (!(media instanceof Book))
            throw new Exception("Select a book");

        Book book = (Book) media;
        System.out.print("Enter quantity: ");
        int quantity = Integer.parseInt(input.nextLine());
        book.restock(quantity);
    }//restock

    public static void recommendMovies(Scanner input, Store store) throws Exception{
        Media media = selectMedia(input,store,null);
        if (!(media instanceof Movie))
            throw new Exception("Select a movie");
        Movie movie = (Movie) media;

        ArrayList<Movie> movieCatalog = new ArrayList<>();

        for (Media item : store.getMediaList()) {
            if (item instanceof Movie)
                movieCatalog.add((Movie) item);
        }

        if (movie.recommendSimilarMovie(movieCatalog).isEmpty()) {
            System.out.println("No similar movies found");

        } else {
            for (Movie m : movie.recommendSimilarMovie(movieCatalog)) {
                System.out.println(m);
            }
        }
    }//recommendMovies

    public static void generatePlaylist(Scanner input, Store store) throws Exception{
        Media media = selectMedia(input, store,null);

        if (!(media instanceof Music))
            throw new Exception("Select music");

        Music music = (Music) media;

        ArrayList<Music> musicCatalog = new ArrayList<>();

        for (Media item : store.getMediaList()) {
            if (item instanceof Music)
                musicCatalog.add((Music) item);
        }

        if (music.generatePlayList(musicCatalog).isEmpty()) {

            System.out.println("No similar music found");

        } else {

            for (Music m : music.generatePlayList(musicCatalog)) {

                System.out.println(m);
            }
        }
    }//generatePlayList

}