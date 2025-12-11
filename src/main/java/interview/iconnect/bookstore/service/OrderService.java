package interview.iconnect.bookstore.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import interview.iconnect.bookstore.entity.Books;
import interview.iconnect.bookstore.entity.Orders;
import interview.iconnect.bookstore.entity.OrderItem;
import interview.iconnect.bookstore.entity.Users;
import interview.iconnect.bookstore.model.request.ListItems;
import interview.iconnect.bookstore.model.request.OrderRequest;
import interview.iconnect.bookstore.model.response.ResponseMap;
import interview.iconnect.bookstore.repository.BookRepository;
import interview.iconnect.bookstore.repository.OrderRepository;
import interview.iconnect.bookstore.repository.UserRepository;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;
    
    @Autowired
    private BookRepository bookRepository;
    
    @Autowired
    private UserRepository userRepository;

    // =============================
    // CREATE ORDER
    // =============================
    @Transactional 
    public ResponseMap createOrder(String userEmail, OrderRequest request) {
        ResponseMap response = new ResponseMap();

        try {
            Users user = userRepository.findByEmail(userEmail)
                    .orElseThrow(() -> new RuntimeException("User not found"));

            Orders order = new Orders();
            order.setUser(user);
            order.setStatus("PENDING");

            List<OrderItem> items = new ArrayList<>();
            BigDecimal total = BigDecimal.ZERO;

            for (ListItems it : request.getItems()) {
                Books book = bookRepository.findByIdForUpdate(it.getBookId())
                        .orElseThrow(() -> new RuntimeException("Book not found ID: " + it.getBookId()));

                if (book.getStock() < it.getQuantity()) {
                    throw new RuntimeException("Insufficient stock for book: " + book.getTitle());
                }

                // Kurangi Stok
                book.setStock(book.getStock() - it.getQuantity());
                bookRepository.save(book);

                // Buat Order Item
                OrderItem oi = new OrderItem();
                oi.setBook(book);
                oi.setQuantity(it.getQuantity());
                oi.setPrice(book.getPrice());
            
                items.add(oi);

                total = total.add(book.getPrice().multiply(BigDecimal.valueOf(it.getQuantity())));
            }

            order.setTotalPrice(total);
            order.setItems(items);

            orderRepository.save(order);

            // Buat Result Map
            Map<String, Object> resultMap = new HashMap<>();
            resultMap.put("orderId", order.getId());
            resultMap.put("totalPrice", order.getTotalPrice());
            resultMap.put("status", order.getStatus());

            response.setStatus(true);
            response.setStatusCode("200");
            response.setResponseCode("00");
            response.setResponseMessage("Order created successfully");
            response.setResult(resultMap);

        } catch (Exception e) {
            response.setStatus(false);
            response.setStatusCode("200"); 
            response.setResponseCode("99");
            response.setResponseMessage("Failed to create order: " + e.getMessage());
        }

        return response;
    }

    // =============================
    // GET MY ORDERS
    // =============================
    public ResponseMap getOrdersForUser(String userEmail) {
        ResponseMap response = new ResponseMap();
        Optional<Users> userOptional = userRepository.findByEmail(userEmail);

        if (userOptional.isPresent()) {
            List<Orders> orders = orderRepository.findByUserId(userOptional.get().getId());
            
            Map<String, Object> resultMap = new HashMap<>();
            resultMap.put("orders", orders);

            response.setStatus(true);
            response.setStatusCode("200");
            response.setResponseCode("00");
            response.setResponseMessage("Success get orders");
            response.setResult(resultMap);
        } else {
            response.setStatus(false);
            response.setStatusCode("200");
            response.setResponseCode("99");
            response.setResponseMessage("User not found");
        }
        return response;
    }

    // =============================
    // GET ORDER BY ID
    // =============================
    public ResponseMap getOrderById(Long orderId) {
        ResponseMap response = new ResponseMap();
        Optional<Orders> orderOptional = orderRepository.findById(orderId);

        if (orderOptional.isPresent()) {
            Map<String, Object> resultMap = new HashMap<>();
            resultMap.put("order", orderOptional.get());

            response.setStatus(true);
            response.setStatusCode("200");
            response.setResponseCode("00");
            response.setResponseMessage("Success get order detail");
            response.setResult(resultMap);
        } else {
            response.setStatus(false);
            response.setStatusCode("200");
            response.setResponseCode("99");
            response.setResponseMessage("Order ID not found");
        }
        return response;
    }

    // =============================
    // PAY ORDER
    // =============================
    @Transactional
    public ResponseMap payOrder(Long orderId, String userEmail) {
        ResponseMap response = new ResponseMap();

        try {
            Orders order = orderRepository.findById(orderId)
                    .orElseThrow(() -> new RuntimeException("Order not found"));

            if (!order.getUser().getEmail().equals(userEmail)) {
                throw new RuntimeException("Not authorized to pay this order");
            }

            if (!"PENDING".equals(order.getStatus())) {
                throw new RuntimeException("Order not payable (Status: " + order.getStatus() + ")");
            }

            order.setStatus("PAID");
            orderRepository.save(order);

            Map<String, Object> resultMap = new HashMap<>();
            resultMap.put("orderId", order.getId());
            resultMap.put("status", order.getStatus());

            response.setStatus(true);
            response.setStatusCode("200");
            response.setResponseCode("00");
            response.setResponseMessage("Payment successful");
            response.setResult(resultMap);

        } catch (Exception e) {
            response.setStatus(false);
            response.setStatusCode("200");
            response.setResponseCode("99");
            response.setResponseMessage("Payment failed: " + e.getMessage());
        }

        return response;
    }
}