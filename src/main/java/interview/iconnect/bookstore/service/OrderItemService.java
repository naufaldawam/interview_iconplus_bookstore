package interview.iconnect.bookstore.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import interview.iconnect.bookstore.entity.OrderItem;
import interview.iconnect.bookstore.model.response.ResponseMap;
import interview.iconnect.bookstore.repository.OrderItemRepository;

@Service
public class OrderItemService {
    
    @Autowired
    private OrderItemRepository orderItemRepository;

    public ResponseMap getAll() {
        ResponseMap response = new ResponseMap();
        List<OrderItem> list = orderItemRepository.findAll();

        Map<String, Object> resultMap = new HashMap<>();
        resultMap.put("items", list);

        response.setStatus(true);
        response.setStatusCode("200");
        response.setResponseCode("00");
        response.setResponseMessage("Success get all order items");
        response.setResult(resultMap);

        return response;
    }

    public ResponseMap getById(Long id) {
        ResponseMap response = new ResponseMap();
        Optional<OrderItem> opt = orderItemRepository.findById(id);

        if (opt.isPresent()) {
            Map<String, Object> resultMap = new HashMap<>();
            resultMap.put("item", opt.get());

            response.setStatus(true);
            response.setStatusCode("200");
            response.setResponseCode("00");
            response.setResponseMessage("Success get order item");
            response.setResult(resultMap);
        } else {
            response.setStatus(false);
            response.setStatusCode("200");
            response.setResponseCode("99");
            response.setResponseMessage("Order Item not found");
        }
        return response;
    }
}