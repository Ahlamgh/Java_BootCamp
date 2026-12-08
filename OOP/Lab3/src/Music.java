import java.util.ArrayList;

public class Music extends Media{

    private String artist;

    public Music(String title, String auteur, String ISBN, double price, String artist) {
        super(title, auteur, ISBN, price);
        this.artist = artist;
    }

    public void listen(User user)throws Exception{
        if(user == null)
            new Exception("user is empty");
        user.addPurchaseMedia(this);
    }
    public ArrayList<Music> generatePlayList(ArrayList<Music> musicCat){
        ArrayList<Music> playList= new ArrayList<>();
        for(Music m : musicCat)
            if(m.getArtist().equalsIgnoreCase(this.artist))
                playList.add(m);
        return playList;
    }

    public String getMediaType(){
        if (getPrice()>=10)
            return "Premium Music";
        else
            return "Music";
    }

    public String toString(){
        return super.toString() + ", Artist: " + artist;
    }
    //-------------------Getter&Setter-----------------------
    public String getArtist() {
        return artist;
    }
    public void setArtist(String artist) throws Exception{
        if (artist == null || artist.isEmpty())
            throw new Exception("Invalid artist");
        this.artist = artist;
    }
}
