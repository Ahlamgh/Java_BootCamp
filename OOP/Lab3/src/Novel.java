public class Novel extends Book{

    private String genre;

    public Novel(String title, String auteur, String ISBN, double price, int stock, String genre) {
        super(title, auteur, ISBN, price, stock);
        this.genre = genre;
    }

    public String getMediaType(){
        if (getAvrageRating()>=4.5)
            return "BestSelling Novel";
        else
            return "Novel";
    }

    public String toString() {
        return super.toString() + ", Genre: " + genre;
    }
    //--------Getter&Setter---------------------------------
    public String getGenre() {
        return genre;
    }
    public void setGenre(String genre) throws Exception{
        if (genre == null || genre.isBlank())
            throw new Exception("Invalid genre");
        this.genre = genre;
    }
}
