package interview.iconnect.bookstore.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import interview.iconnect.bookstore.entity.Category;
import interview.iconnect.bookstore.model.response.ResponseMap;
import interview.iconnect.bookstore.repository.CategoryRepository;

@Service
public class CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    // CREATE
    public ResponseMap create(Category category) {
        ResponseMap response = new ResponseMap();
        try {
            categoryRepository.save(category);

            Map<String, Object> resultMap = new HashMap<>();
            resultMap.put("id", category.getId());
            resultMap.put("name", category.getName());

            response.setStatus(true);
            response.setStatusCode("200");
            response.setResponseCode("00");
            response.setResponseMessage("Category created successfully");
            response.setResult(resultMap);
        } catch (Exception e) {
            response.setStatus(false);
            response.setStatusCode("500");
            response.setResponseCode("99");
            response.setResponseMessage("Error: " + e.getMessage());
        }
        return response;
    }

    // GET ALL
    public ResponseMap getAll() {
        ResponseMap response = new ResponseMap();
        List<Category> list = categoryRepository.findAll();

        Map<String, Object> resultMap = new HashMap<>();
        resultMap.put("categories", list);

        response.setStatus(true);
        response.setStatusCode("200");
        response.setResponseCode("00");
        response.setResponseMessage("Success get all categories");
        response.setResult(resultMap);

        return response;
    }

    // GET BY ID
    public ResponseMap getById(Long id) {
        ResponseMap response = new ResponseMap();
        Optional<Category> opt = categoryRepository.findById(id);

        if (opt.isPresent()) {
            Map<String, Object> resultMap = new HashMap<>();
            resultMap.put("category", opt.get());
            
            response.setStatus(true);
            response.setStatusCode("200");
            response.setResponseCode("00");
            response.setResponseMessage("Success get category");
            response.setResult(resultMap);
        } else {
            response.setStatus(false);
            response.setStatusCode("200");
            response.setResponseCode("99");
            response.setResponseMessage("Category not found");
        }
        return response;
    }

    // UPDATE
    public ResponseMap update(Long id, Category updated) {
        ResponseMap response = new ResponseMap();
        Optional<Category> opt = categoryRepository.findById(id);

        if (opt.isPresent()) {
            Category cat = opt.get();
            cat.setName(updated.getName());
            cat.setDescription(updated.getDescription());
            categoryRepository.save(cat);

            response.setStatus(true);
            response.setStatusCode("200");
            response.setResponseCode("00");
            response.setResponseMessage("Category updated");
            response.setResult(null);
        } else {
            response.setStatus(false);
            response.setStatusCode("200");
            response.setResponseCode("99");
            response.setResponseMessage("Category ID not found");
        }
        return response;
    }

    // DELETE
    public ResponseMap delete(Long id) {
        ResponseMap response = new ResponseMap();
        if (categoryRepository.existsById(id)) {
            categoryRepository.deleteById(id);
            response.setStatus(true);
            response.setStatusCode("200");
            response.setResponseCode("00");
            response.setResponseMessage("Category deleted");
        } else {
            response.setStatus(false);
            response.setStatusCode("200");
            response.setResponseCode("99");
            response.setResponseMessage("Category ID not found");
        }
        return response;
    }
}