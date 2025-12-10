package interview.iconnect.bookstore.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import interview.iconnect.bookstore.entity.Orders;

public interface OrderRepository extends JpaRepository<Orders, Integer> {
    
    // Reporting 1: Total Omzet & Buku Terjual [cite: 51]
    @Query("SELECT new com.example.dto.SalesReportDTO(SUM(o.totalPrice), SUM(oi.quantity)) " +
           "FROM Order o JOIN o.orderItems oi WHERE o.status = 'PAID'")
    SalesReportDTO getSalesReport();

    // Reporting 2: Bestseller (Top 3) [cite: 52]
    @Query(value = "SELECT b.title, SUM(oi.quantity) as total_sold " +
                   "FROM order_items oi " +
                   "JOIN books b ON oi.book_id = b.id " +
                   "JOIN orders o ON oi.order_id = o.id " +
                   "WHERE o.status = 'PAID' " +
                   "GROUP BY b.id, b.title " +
                   "ORDER BY total_sold DESC LIMIT 3", nativeQuery = true)
    List<Object[]> findBestSellers();
}

