package LibraryManagementAPI.Entity;

import jakarta.persistence.*;

//create table admin_table(
//        id int primary key auto_increment,
//        name varchar(50),
//        address varchar(50),
//        admin_id int,
//        constraint fk_key_admin_id foreign key(admin_id) references username_and_pass(id)
//        );
@Entity
@Table(name = "admin_table")
public class Admin {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private String address;
    @OneToOne(cascade= CascadeType.ALL)
    @JoinColumn(name="admin_id")
    private AuthenticationEntity authenticationEntity;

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
