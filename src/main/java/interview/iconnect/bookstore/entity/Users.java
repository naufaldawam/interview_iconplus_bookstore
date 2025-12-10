// package interview.iconnect.bookstore.entity;

// import java.time.LocalDateTime;

// import org.hibernate.annotations.CreationTimestamp;

// import jakarta.persistence.Column;
// import jakarta.persistence.Entity;
// import jakarta.persistence.EnumType;
// import jakarta.persistence.Enumerated;
// import jakarta.persistence.GeneratedValue;
// import jakarta.persistence.GenerationType;
// import jakarta.persistence.Id;
// import jakarta.persistence.Table;
// import lombok.Data;

// @Entity
// @Table(name = "users") // 'user' adalah reserved keyword di Postgres
// @Data
// public class Users {
//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Integer id;

//     private String name;

//     @Column(unique = true, nullable = false)
//     private String email;

//     @Column(nullable = false)
//     private String password; // Hash password disimpan di sini [cite: 57]

//     @Enumerated(EnumType.STRING)
//     private Role role; // Enum: USER, ADMIN

//     @CreationTimestamp
//     private LocalDateTime createdAt;
// }

package interview.iconnect.bookstore.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.Instant;

@Entity
@Table(name = "users")
@Data
public class Users {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;

    private String name;

    @Column(unique = true) 
    private String email;
    
    private String password;
    
    @Column(nullable = false) 
    private String role; // 'user' or 'admin'
    
    private Instant createdAt = Instant.now();
}