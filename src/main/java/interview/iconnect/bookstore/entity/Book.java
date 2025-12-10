package interview.iconnect.bookstore.entity;

import java.math.BigDecimal;
import java.util.Locale.Category;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "books")
@Data
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String title;
    private String author;
    private BigDecimal price;
    private Integer stock;
    private Integer year;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;

    @Lob // Untuk menyimpan Base64 [cite: 17]
    @Column(columnDefinition = "TEXT")
    private String imageBase64;
}