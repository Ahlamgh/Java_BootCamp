import java.util.ArrayList;

public class Store {

    private ArrayList<Media> mediaList;
    private ArrayList<User> usersList;

    public Store(){
        mediaList = new ArrayList<>();
        usersList = new ArrayList<>();
    }
    //----------------------Methods--------------------
    public void addUser(User user){
        usersList.add(user);
    }
    public void displayUsers(){
       for(User user : usersList){
           System.out.println(" User name : "+ user.getUserName());
           System.out.println(" User email : "+ user.getEmail());
       }

    }
    public void addMedia(Media media) throws Exception{

        if (media == null)
            throw new Exception("Invalid media");

        for (Media m : mediaList) {
            if (m.getISBN().equalsIgnoreCase(media.getISBN()))
                throw new Exception("ISBN already exists");
        }
        mediaList.add(media);
    }

    public void displayMedias() {
        int i =1;
        if(!mediaList.isEmpty() && mediaList.size()>0)
            for (Media media : mediaList) {
                //System.out.print(media.getMediaType());
                System.out.print(i+ ". ");
                System.out.println(media);
                i++;
            }
    }

    public Book searchBook(String title) throws Exception{
        if (title == null || title.isEmpty())
            throw new Exception("Invalid title");
        for (Media media : mediaList) {
            if (media instanceof Book && media.getTitle().equalsIgnoreCase(title)) {
                return (Book) media;
            }
        }

        return null;
    }
    //--------------------Getter&Setter--------------------

    public ArrayList<Media> getMediaList() {
        return mediaList;
    }

    public void setMediaList(ArrayList<Media> mediaList) {
        this.mediaList = mediaList;
    }

    public ArrayList<User> getUsersList() {
        return usersList;
    }

    public void setUsersList(ArrayList<User> usersList) {
        this.usersList = usersList;
    }
}
