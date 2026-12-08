import java.util.ArrayList;

public class Movie extends Media{
    private int duration;

    public Movie(String title, String auteur, String ISBN, double price, int duration) {
        super(title, auteur, ISBN, price);
        this.duration= duration;
    }

    public void watch(User user)throws Exception{
        if (user == null)
            throw new Exception("Invalid user");
        user.addPurchaseMedia(this);
    }

    public ArrayList<Movie> recommendSimilarMovie(ArrayList<Movie> movieCat){
        ArrayList<Movie> similarMovieList = new ArrayList<>();
        for(Movie m : movieCat)
            if(m.getAuthor().equalsIgnoreCase(this.getAuthor()) && !m.getISBN().equalsIgnoreCase(getISBN()))
                similarMovieList.add(m);
        return similarMovieList;
    }

    public String getMediaType(){
        if (getDuration() > 120)
            return "Long Movie";
        else
            return "Movie";
    }

    public String toString(){
        return super.toString() + ", Duration: " + duration + " minutes";
    }


    //------------------Getter&Setter-------------------------------
    public int getDuration() {
        return duration;
    }
    public void setDuration(int duration) throws Exception{
        if (duration <= 0)
            throw new Exception("Invalid duration");
        this.duration = duration;
    }
}
