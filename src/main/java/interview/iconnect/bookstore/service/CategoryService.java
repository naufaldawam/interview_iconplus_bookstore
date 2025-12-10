package interview.iconnect.bookstore.service;

import java.util.List;

import org.springframework.stereotype.Service;

import interview.iconnect.bookstore.entity.Category;
import interview.iconnect.bookstore.repository.CategoryRepository;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    // CREATE
    public Category create(Category category) {
        return categoryRepository.save(category);
    }

    // GET ALL
    public List<Category> getAll() {
        return categoryRepository.findAll();
    }

    // GET BY ID
    public Category getById(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));
    }

    // UPDATE
    public Category update(Long id, Category updated) {
        Category category = getById(id);

        category.setName(updated.getName());
        category.setDescription(updated.getDescription());

        return categoryRepository.save(category);
    }

    // DELETE
    public void delete(Long id) {
        Category category = getById(id);
        categoryRepository.delete(category);
    }
}
