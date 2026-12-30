package org.yearup.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.yearup.models.Category;
import org.yearup.repository.CategoryRepository;

import java.util.List;

/**
 * Contains the business logic for category operations.
 */
@Service
public class CategoryService
{
    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository)
    {
        this.categoryRepository = categoryRepository;
    }

    // Retrieve every category from the database.
    public List<Category> getAllCategories()
    {
        return categoryRepository.findAll();
    }

    // Return null when no category matches the supplied ID.
    public Category getById(int categoryId)
    {
        return categoryRepository.findById(categoryId).orElse(null);
    }

    // Save a new category. Reset the ID so the database generates it.
    public Category create(Category category)
    {
        category.setCategoryId(0);
        return categoryRepository.save(category);
    }

    // Update the editable fields on the existing database record.
    public Category update(int categoryId, Category category)
    {
        Category existing = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Category not found."));

        existing.setName(category.getName());
        existing.setDescription(category.getDescription());

        return categoryRepository.save(existing);
    }

    // Delete the category only when it exists.
    public void delete(int categoryId)
    {
        if (!categoryRepository.existsById(categoryId))
        {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Category not found.");
        }

        categoryRepository.deleteById(categoryId);
    }
}
