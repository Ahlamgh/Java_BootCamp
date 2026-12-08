import javax.swing.*;
import java.util.ArrayList;

public class Book extends Media{

    private int stock;
    private ArrayList<Review> reviewsList;

    public Book(String title, String auteur, String ISBN, double price, int stock) {
        super(title, auteur, ISBN, price);
        this.stock= stock;
        reviewsList = new ArrayList<>();
    }
    //------------------------------Methods---------------------------------------------

    public void addReview(Review review)throws Exception{
        if (review == null)
            throw new Exception("Invalid review");

        for (Review r : reviewsList) {
            if (r.getUserName().equalsIgnoreCase(review.getUserName())) {
                throw new Exception("User already reviewed this book");
            }
        }
        reviewsList.add(review);
    }

    public double getAvrageRating(){
        double sum = 0;
        if (reviewsList.isEmpty())
            return 0;
        for (Review review : reviewsList) {
            sum += review.getRating();
        }
        return sum / reviewsList.size();
    }

    public void purchase(User user)throws Exception{
        if (user == null)
            throw new Exception("Invalid user");
        if (stock <= 0)
            throw new Exception("Book is out of stock");
        user.addPurchaseMedia(this);
        stock--;
    }

    public boolean isBestSeller(){
        return (getAvrageRating() >= 4.5);
    }
    public void restock(int quantity){
        if (quantity <= 0)
            throw new IllegalArgumentException("Invalid quantity");

        stock += quantity;
        System.out.println("Book restocked. Stock: " + stock);

    }

    public String getMediaType(){
        if (getAvrageRating() >= 4.5)
            return "BestSeller Book";
        else
            return "Book";
    }

    public String toString() {
        return super.toString()
                + ", Stock: " + stock + ", Average Rating: " + getAvrageRating();
    }

    //--------------------------Getters&Setters-----------------------------------------
    public int getStock() {
        return stock;
    }
    public void setStock(int stock)throws Exception {
        if (stock < 0)
            throw new Exception("Invalid stock");
        this.stock = stock;
    }

    public ArrayList<Review> getReviewsList() {
        return reviewsList;
    }
    public void setReviewsList(ArrayList<Review> reviewsList) {
        this.reviewsList = reviewsList;
    }
}
