package interview.iconnect.bookstore.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import interview.iconnect.bookstore.entity.Books;
import interview.iconnect.bookstore.entity.Orders;
import interview.iconnect.bookstore.entity.OrderItem;
import interview.iconnect.bookstore.entity.Users;
import interview.iconnect.bookstore.model.request.ListItems;
import interview.iconnect.bookstore.model.request.OrderRequest;
import interview.iconnect.bookstore.repository.BookRepository;
import interview.iconnect.bookstore.repository.OrderRepository;
import interview.iconnect.bookstore.repository.UserRepository;

@Service
public class OrderService {
    
    private final OrderRepository orderRepository;
    private final BookRepository bookRepository;
    private final UserRepository userRepository;

    public OrderService(
            OrderRepository orderRepository,
            BookRepository bookRepository,
            UserRepository userRepository
    ) {
        this.orderRepository = orderRepository;
        this.bookRepository = bookRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public Orders createOrder(String userEmail, OrderRequest request) {

        Users user = userRepository
                .findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Orders order = new Orders();
        order.setUser(user);
        order.setStatus("PENDING");

        List<OrderItem> items = new ArrayList<>();
        BigDecimal total = BigDecimal.ZERO;

        for (ListItems it : request.getItems()) {

            Books book = bookRepository
                    .findByIdForUpdate(it.getBookId())
                    .orElseThrow(() ->
                            new RuntimeException("Book not found: " + it.getBookId())
                    );

            if (book.getStock() < it.getQuantity()) {
                throw new RuntimeException(
                        "Insufficient stock for book: " + book.getTitle()
                );
            }

            // Reduce stock
            book.setStock(book.getStock() - it.getQuantity());
            bookRepository.save(book);

            // Create order item
            OrderItem oi = new OrderItem();
            oi.setBook(book);
            oi.setQuantity(it.getQuantity());
            oi.setPrice(book.getPrice());

            items.add(oi);

            total = total.add(
                    book.getPrice().multiply(BigDecimal.valueOf(it.getQuantity()))
            );
        }

        order.setTotalPrice(total);
        order.setItems(items);

        return orderRepository.save(order);
    }

    public List<Orders> getOrdersForUser(String userEmail) {
        Users user = userRepository
                .findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        return orderRepository.findByUserId(user.getId());
    }

    public Orders getOrderById(Long orderId) {
        return orderRepository
                .findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }

    @Transactional
    public Orders payOrder(Long orderId, String userEmail) {

        Orders order = orderRepository
                .findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        if (!order.getUser().getEmail().equals(userEmail)) {
            throw new RuntimeException("Not authorized to pay this order");
        }

        if (!"PENDING".equals(order.getStatus())) {
            throw new RuntimeException("Order not payable in status: " + order.getStatus());
        }

        order.setStatus("PAID");
        return orderRepository.save(order);
    }
}
