package interview.iconnect.bookstore.controller;

import java.security.Principal;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import interview.iconnect.bookstore.entity.Orders;
import interview.iconnect.bookstore.model.request.OrderRequest;
import interview.iconnect.bookstore.service.OrderService;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    // =============================
    // CREATE ORDER (user)
    // =============================
    @PostMapping
    public ResponseEntity<Orders> createOrder(
            @RequestBody OrderRequest request,
            Principal principal
    ) {
        String userEmail = principal.getName();
        return ResponseEntity.ok(orderService.createOrder(userEmail, request));
    }


    // =============================
    // GET ALL ORDERS OF USER
    // =============================
    @GetMapping
    public ResponseEntity<List<Orders>> getOrdersForUser(Principal principal) {
        String userEmail = principal.getName();
        return ResponseEntity.ok(orderService.getOrdersForUser(userEmail));
    }


    // =============================
    // GET ORDER BY ID
    // =============================
    @GetMapping("/{orderId}")
    public ResponseEntity<Orders> getOrderById(@PathVariable Long orderId) {
        return ResponseEntity.ok(orderService.getOrderById(orderId));
    }


    // =============================
    // PAY ORDER
    // =============================
    @PostMapping("/{orderId}/pay")
    public ResponseEntity<Orders> payOrder(
            @PathVariable Long orderId,
            Principal principal
    ) {
        String userEmail = principal.getName();
        return ResponseEntity.ok(orderService.payOrder(orderId, userEmail));
    }
}


// 1️⃣ Create Order

// POST /api/orders

// Body:

// {
//   "items": [
//     { "bookId": 1, "quantity": 2 },
//     { "bookId": 3, "quantity": 1 }
//   ]
// }


// token harus ada supaya Principal principal dapat email.

// 2️⃣ Get User Orders

// GET /api/orders

// 3️⃣ Pay Order

// POST /api/orders/5/pay