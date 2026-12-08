import java.util.ArrayList;

public class User {

    private String userName;
    private String email;
    private ArrayList<Media> purchaseMediaList;
    private ArrayList<Media>  shoppingCartMedia;


    public User(String username, String email) {
        this.userName = userName;
        this.email = email;
        purchaseMediaList = new ArrayList<>();
        shoppingCartMedia = new ArrayList<>();
    }
//-------------------------------Method-----------------------------------------------
    public void addToCart(Media media)throws Exception{
        if (media == null)
            throw new Exception("Invalid media");
        for (Media item : shoppingCartMedia) {
            if (item.getISBN().equals(media.getISBN()))
                throw new Exception("Item already in cart");
        }
        shoppingCartMedia.add(media);
        System.out.println(media.getTitle() + " added to cart");
    }

    public void removeFromCart(Media media){
        if (shoppingCartMedia.remove(media))
            System.out.println("Item removed from cart");
        else
            System.out.println("Item not found in cart");
    }

    public void checkout()throws Exception{
        if (shoppingCartMedia.isEmpty()) {
            System.out.println("Shopping cart is empty");
            return;
        }

        for (Media media : shoppingCartMedia) {
            if (media instanceof Book) {
                Book book = (Book) media;
                book.purchase(this);
            } else {
                addPurchaseMedia(media);
            }
        }
        shoppingCartMedia.clear();
    }

    public void addPurchaseMedia(Media purchaseMedia)throws Exception{
        if (purchaseMedia == null)
            throw new Exception("Invalid media");
        purchaseMediaList.add(purchaseMedia);
    }

//-------------------------Getter&Setter-----------------------------------------------
    public String getUserName() {
        return userName;
    }
    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        if(email.contains("@"))
            this.email = email;
        else
            System.out.println("enter valid email");
    }

    public ArrayList<Media> getPurchaseMediaList() {
        return purchaseMediaList;
    }
    public void setPurchaseMediaList(ArrayList<Media> purchaseMediaList) {
        this.purchaseMediaList = purchaseMediaList;
    }

    public ArrayList<Media> getShoppingCartMedia() {
        return shoppingCartMedia;
    }
    public void setShoppingCartMedia(ArrayList<Media> shoppingCartMedia) {
        this.shoppingCartMedia = shoppingCartMedia;
    }
}
