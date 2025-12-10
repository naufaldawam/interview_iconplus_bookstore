package interview.iconnect.bookstore.repository;

import org.hibernate.query.Page;
import org.springframework.boot.data.autoconfigure.web.DataWebProperties.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import interview.iconnect.bookstore.entity.Book;

public interface BookRepository extends JpaRepository<Book, Integer> {
    // Reporting 3: Statistik Harga [cite: 53]
    @Query("SELECT new com.example.dto.PriceStatsDTO(MIN(b.price), MAX(b.price), AVG(b.price)) FROM Book b")
    PriceStatsDTO getPriceStatistics();
    
    // Search & Filter [cite: 37]
    Page<Book> findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCase(String title, String author, Pageable pageable);
    Page<Book> findByCategoryId(Integer categoryId, Pageable pageable);
}