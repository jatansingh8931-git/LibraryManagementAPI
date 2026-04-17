package LibraryManagementAPI.Entity;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;

import java.time.LocalDate;

//create table transaction_history(
//        id int primary key auto_increment,
//        member_id int,
//        book_id int,
//        issue_date date,
//        return_date date,
//        renew_date date,
//        is_active boolean,
//        constraint fk_key_member foreign key(member_id) references member_table(id),
//        constraint fk_key_book foreign key(book_id) references book_list(id)
//        );
@Entity
@Table(name="transaction_history")
public class transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @ManyToOne
    @JoinColumn(name="book_id")
    private Book book;
    @ManyToOne
    @JoinColumn(name="member_id")
    @JsonIgnore
    private Member member;
    private LocalDate issue_date;
    private LocalDate return_date;
    private LocalDate renew_date;
    private boolean is_active;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public Member getMember() {
        return member;
    }

    public void setMember(Member member) {
        this.member = member;
    }

    public LocalDate getIssue_date() {
        return issue_date;
    }

    public void setIssue_date(LocalDate issue_date) {
        this.issue_date = issue_date;
    }

    public LocalDate getReturn_date() {
        return return_date;
    }

    public void setReturn_date(LocalDate return_date) {
        this.return_date = return_date;
    }

    public LocalDate getRenew_date() {
        return renew_date;
    }

    public void setRenew_date(LocalDate renew_date) {
        this.renew_date = renew_date;
    }

    public boolean isIs_active() {
        return is_active;
    }

    public void setIs_active(boolean is_active) {
        this.is_active = is_active;
    }
}
