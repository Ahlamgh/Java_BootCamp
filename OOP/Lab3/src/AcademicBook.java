public class AcademicBook extends Book{

    private String subject;

    public AcademicBook(String title, String auteur, String ISBN, double price, int stock, String subject) {
        super(title, auteur, ISBN, price, stock);
        this.subject = subject;
    }

    public String getMediaType(){
        if (getAvrageRating()>=4.5)
            return "BestSelling AcademicBook";
        else
            return "AcademicBook";
    }

    public String toString(){
        return super.toString() + ", Subject: " + subject;
    }
    //-----------------------------------------------
    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject)throws Exception {
        if (subject == null || subject.isBlank())
            throw new Exception("Invalid subject");
        this.subject = subject;
    }
}
