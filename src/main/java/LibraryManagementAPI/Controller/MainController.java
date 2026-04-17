package LibraryManagementAPI.Controller;


import LibraryManagementAPI.AuthenticationAndAuthorization.passWordEncoder;
import LibraryManagementAPI.Entity.*;
import LibraryManagementAPI.Entity.AuthenticationEntity;
import LibraryManagementAPI.Model.AuthenticationModel;
import LibraryManagementAPI.Model.BookModel;
import LibraryManagementAPI.Repository.AdminRepo;
import LibraryManagementAPI.Repository.AuthenticationRepo;
import LibraryManagementAPI.Repository.BookRepo;
import LibraryManagementAPI.Repository.MemberRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/library")
public class MainController {
    @Autowired
    private BookRepo bookRepo;
    @Autowired
    private passWordEncoder passWordEncoder;
    @Autowired
    AuthenticationRepo authenticationRepo;
    @Autowired
    MemberRepo memberRepo;
    @Autowired
    AdminRepo adminRepo;
    @PostMapping("/Register/Admin")
    @PreAuthorize("hasRole('ADMIN')")
    public String registerAdmin(@RequestBody AuthenticationModel authentication){
        AuthenticationEntity user=new AuthenticationEntity();
        user.setUsername(authentication.getUsername());
        user.setPassword(authentication.getPassword());
        user.setRole("ROLE_ADMIN");
        user=passWordEncoder.saveEncodedPassword(user);
        Admin admin=new Admin();
        admin.setName(authentication.getName());
        admin.setAddress(authentication.getAddress());
        admin.setAuthentication(user);
        user.setAdmin(admin);
        //cascade will save user
        adminRepo.save(admin);
        return "New Admin Registerd";
    }
    @PostMapping("/Register/Member")
    public String registerMember(@RequestBody AuthenticationModel authentication){
        AuthenticationEntity user=new AuthenticationEntity();
        user.setUsername(authentication.getUsername());
        user.setPassword(authentication.getPassword());
        user.setRole("ROLE_MEMBER");
        user=passWordEncoder.saveEncodedPassword(user);
        Member member=new Member();
        member.setName(authentication.getName());
        member.setAddress(authentication.getAddress());
        member.setAuthentication(user);
        user.setMember(member);// bidirectional consistency
        //save member cascade will save user
        memberRepo.save(member);
        return "New Member Registered";
    }
    //BOOK
    @PostMapping("/addBook")
    @PreAuthorize("hasRole('ADMIN')")
    public String addBook(@RequestBody BookModel book){
        Book b1=new Book();
        b1.setTitle(book.getTitle());
        b1.setAuthor(book.getAuthor());
        b1.setStatus("AVAILABLE");
        bookRepo.save(b1);
        return "book added";
    }
    @GetMapping("/getBook")
    public List<Book> getBook(){
        List<Book> books=bookRepo.findAll();
        return books;
    }
    @GetMapping("/checkBook")
    public String checkBook(@RequestBody BookModel bookModel){
        Book book=bookRepo.findBytitle(bookModel.getTitle());
        if(book!=null){
            return  "Book{" +
                    "title='" + book.getTitle() + '\'' +
                    ", author='" + book.getAuthor() + '\'' +
                    ", status=" + book.getStatus() +
                    '}';
        }
        return "No Book Found ";
    }
    @GetMapping("/deleteBook")
    @PreAuthorize("hasRole('ADMIN')")
    public String deleteBook(@RequestBody BookModel bookModel){
        Book book=bookRepo.findBytitle(bookModel.getTitle());
        if(book!=null){
            bookRepo.delete(book);
            return "Book deleted "+book.getTitle();
        }
        return "Book Not Exist";
    }
    @PostMapping("/issueBook")
    @PreAuthorize("hasRole('MEMBER')")
    public String issueBook(@RequestBody BookModel book) {
        Authentication authenticationEntity = SecurityContextHolder.getContext().getAuthentication();
        String username= authenticationEntity.getName();
        AuthenticationEntity user=authenticationRepo.findByusername(username);
        Member member=user.getMember();
        Book book1=bookRepo.findBytitle(book.getTitle());
        if(book1==null){
            return "No Book Exist";
        }
        if(book1.getStatus().equals("BORROWED")){
            return "Book is already BORROWED";
        }
        transaction trx=new transaction();
        trx.setMember(member);
        trx.setBook(book1);
        trx.setIssue_date(LocalDate.now());
        trx.setIs_active(true);
        book1.setStatus("BORROWED");
        member.getTransactions().add(trx);
        book1.getTransactions().add(trx);
        memberRepo.save(member);
        return "Book issued successfully";

    }
    @PostMapping("/returnBook")
    @PreAuthorize("hasRole('MEMBER')")
    public String returnBook(@RequestBody BookModel bookModel) {
        Authentication authenticationEntity = SecurityContextHolder.getContext().getAuthentication();
        String username= authenticationEntity.getName();
        AuthenticationEntity user=authenticationRepo.findByusername(username);
        Member member=user.getMember();
        Book book1=bookRepo.findBytitle(bookModel.getTitle());
        if(book1==null){
            return "No Book Exists";
        }
        transaction trx=member.getTransactions().stream()
                .filter(t->t.getBook().getId()==book1.getId()&&t.isIs_active())
                .findFirst()
                .orElseThrow(()->new RuntimeException("No active transaction found"));
        trx.setReturn_date(LocalDate.now());
        trx.setIs_active(false);
        book1.setStatus("AVAILABLE");
        memberRepo.save(member);
        return "Book returned successfully";
    }
    @PostMapping("/renewBook")
    @PreAuthorize("hasRole('MEMBER')")
    public String renewBook(@RequestBody BookModel bookModel) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();

        AuthenticationEntity userEntity = authenticationRepo.findByusername(username);
        Member member = userEntity.getMember();

        Book book = bookRepo.findBytitle(bookModel.getTitle());
        if (book == null) {
            return "No Book Exists";
        }


        transaction trx = member.getTransactions().stream()
                .filter(t -> t.getBook().getId() == book.getId() && t.isIs_active())
                .findFirst()
                .orElseThrow(() -> new RuntimeException("No active transaction found"));

        if (trx.getRenew_date() != null) {
            return "Book already renewed once!";
        }

        trx.setRenew_date(LocalDate.now());
        memberRepo.save(member);
        return "Book renewed successfully!";
    }
    @GetMapping("/allMemebers")
    @PreAuthorize("hasRole('ADMIN')")
    public List<Member> fetchAll(){
        List<Member> members=memberRepo.findAll();
        return members;
    }
    @GetMapping("/member/{name}/active-transactions")
    @PreAuthorize("hasRole('ADMIN') or hasRole('MEMBER')")
    public ResponseEntity<?> getActiveTransactionsByName(@PathVariable String name) {
        Member member = memberRepo.findByName(name);

        if (member == null) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Member does not exist");
        }

        List<transaction> activeTransactions = member.getTransactions()
                .stream()
                .filter(transaction::isIs_active)   // filter only active transactions
                .collect(Collectors.toList());

        return ResponseEntity.ok(activeTransactions);
    }
    @DeleteMapping("/member/{name}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> deleteMemberByName(@PathVariable String name) {
        Member member = memberRepo.findByName(name);

        if (member == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Member does not exist");
        }

        // Mark all books from this member's transactions as AVAILABLE
        member.getTransactions().forEach(t -> {
            Book book = t.getBook();
            if (book != null) {
                book.setStatus("AVAILABLE");
            }
        });

        // Delete the member
        memberRepo.delete(member);

        return ResponseEntity.ok("Member deleted and books marked as AVAILABLE");
    }
    @DeleteMapping("/book/title/{title}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> deleteBookByTitle(@PathVariable String title) {
        Book book = bookRepo.findBytitle(title);

        if (book == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Book does not exist");
        }

        // Optional: mark related transactions inactive before deletion
        book.getTransactions().forEach(t -> t.setIs_active(false));

        bookRepo.delete(book);

        return ResponseEntity.ok("Book deleted successfully");
    }




}
