package LibraryManagementAPI.Entity;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.List;

//create table member_table(
//        id int primary key auto_increment,
//        name varchar(50),
//        address varchar(50),
//        member_id int,
//        constraint fk_key_student_id foreign key(member_id) references username_and_pass(id)
//        );
@Entity
@Table(name = "member_table")
public class Member {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private String address;
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name="member_id")
    @JsonIgnore
    private AuthenticationEntity authenticationEntity;
    @OneToMany(mappedBy = "member",cascade = CascadeType.ALL)
    @JsonIgnore
    List<transaction> transactions;

    @Override
    public String toString() {
        return "Member{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", address='" + address + '\'' +
                '}';
    }

    public List<transaction> getTransactions() {
        return transactions;
    }

    public void setTransactions(List<transaction> transactions) {
        this.transactions = transactions;
    }
    @JsonIgnore
    public AuthenticationEntity getAuthentication() {
        return authenticationEntity;
    }

    public void setAuthentication(AuthenticationEntity authenticationEntity) {
        this.authenticationEntity = authenticationEntity;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

}
