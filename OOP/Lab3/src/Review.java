public class Review {
    private String userName;
    private String comment;
    private int rating;

    //---------------------------Methods--------------------------------------
    public Review(String username, int rating, String comment) {
        this.userName = username;
        this.rating = rating;
        this.comment = comment;
    }
    public String toString() {
        return userName + ": " + rating + "/5 - " + comment;
    }
    //--------------------Getter&Setter-----------------------------------------
    public String getUserName() {
        return userName;
    }
    public void setUserName(String userName) throws Exception{
        if (userName== null || userName.isBlank())
            throw new Exception("Invalid username");
        this.userName = userName;
    }

    public String getComment() {
        return comment;
    }
    public void setComment(String comment) {
        this.comment = comment;
    }

    public int getRating() {
        return rating;
    }
    public void setRating(int rating) throws Exception{
        if (rating < 1 || rating > 5)
            throw new Exception("Rating must be between 1 and 5");
        this.rating = rating;
    }
}
