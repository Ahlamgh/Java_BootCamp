public abstract class Media {

    private String title;
    private String ISBN;
    private String author;
    private double price;

    public Media(String title, String author, String ISBN, double price) {
        this.title = title;
        this.author = author;
        this.ISBN = ISBN;
        this.price = price;
    }

    public String getMediaType() {
        return "Media";
    }

    public String toString() {
        return "Type: " + getClass().getSimpleName()+", Title: " + title
                + ", Auteur: " + author + ", ISBN: " + ISBN
                + ", Price: " + price;
    }
    //-----------Getter&Setter---------------------------------
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        if (title == null || title.isEmpty())
            throw new IllegalArgumentException("invalid title");
        this.title = title;
    }

    public String getISBN() {
        return ISBN;
    }
    public void setISBN(String ISBN) {
        this.ISBN = ISBN;
    }

    public String getAuthor() {
        return author;
    }
    public void setAuthor(String author) {
        this.author = author;
    }

    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        if (!Double.isFinite(price) || price < 0)
            throw new IllegalArgumentException("Invalid price");
        this.price = price;
    }


}
