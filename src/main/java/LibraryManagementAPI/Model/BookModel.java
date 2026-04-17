package LibraryManagementAPI.Model;



//create table book_list(
//        id int primary key auto_increment,
//        title varchar(50),
//        author varchar(50),
//        status int
//);
public class BookModel {
    private String title;
    private String author;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }
}
