package interview.iconnect.bookstore.service;

import java.util.List;

import org.springframework.stereotype.Service;

import interview.iconnect.bookstore.entity.OrderItem;
import interview.iconnect.bookstore.repository.OrderItemRepository;

@Service
public class OrderItemService {
    
    private final OrderItemRepository orderItemRepository;

    public OrderItemService(OrderItemRepository orderItemRepository) {
        this.orderItemRepository = orderItemRepository;
    }

    // GET ALL ORDER ITEMS
    public List<OrderItem> getAll() {
        return orderItemRepository.findAll();
    }

    // GET ONE
    public OrderItem getById(Long id) {
        return orderItemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order item not found"));
    }
}
