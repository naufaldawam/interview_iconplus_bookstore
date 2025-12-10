package interview.iconnect.bookstore.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import interview.iconnect.bookstore.entity.Users;
import interview.iconnect.bookstore.repository.BookRepository;
import interview.iconnect.bookstore.repository.OrderRepository;
import jakarta.transaction.Transactional;

@Service
public class OrderService {

    @Autowired private BookRepository bookRepository;
    @Autowired private OrderRepository orderRepository;

    @Transactional // Wajib atomic: jika satu gagal, semua rollback [cite: 69]
    public Order createOrder(Users user, List<OrderItemRequest> items) {
        Order order = new Order();
        order.setUser(user);
        order.setStatus(OrderStatus.PENDING);
        order.setOrderItems(new ArrayList<>());
        
        BigDecimal grandTotal = BigDecimal.ZERO;

        for (OrderItemRequest itemReq : items) {
            Book book = bookRepository.findById(itemReq.getBookId())
                .orElseThrow(() -> new RuntimeException("Buku tidak ditemukan"));

            // Validasi Stok [cite: 8, 44]
            if (book.getStock() < itemReq.getQuantity()) {
                throw new RuntimeException("Stok tidak cukup untuk buku: " + book.getTitle());
            }

            // Kurangi Stok
            book.setStock(book.getStock() - itemReq.getQuantity());
            bookRepository.save(book);

            // Buat Item
            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setBook(book);
            orderItem.setQuantity(itemReq.getQuantity());
            orderItem.setPrice(book.getPrice());

            order.getOrderItems().add(orderItem);
            
            // Hitung Total Otomatis [cite: 45]
            BigDecimal itemTotal = book.getPrice().multiply(new BigDecimal(itemReq.getQuantity()));
            grandTotal = grandTotal.add(itemTotal);
        }

        order.setTotalPrice(grandTotal);
        return orderRepository.save(order);
    }
}