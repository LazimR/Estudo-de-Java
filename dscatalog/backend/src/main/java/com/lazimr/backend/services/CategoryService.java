package com.lazimr.backend.services;

import com.lazimr.backend.dto.CategoryDTO;
import com.lazimr.backend.entities.Category;
import com.lazimr.backend.repositories.CategoryRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CategoryService {

    private final CategoryRepository repository;

    public CategoryService(CategoryRepository repository){
        this.repository = repository;
    }

    public List<CategoryDTO> findAll(){
        List<Category> categories = repository.findAll();
        return categories.stream().map(CategoryDTO::new).collect(Collectors.toList());
    }

    public CategoryDTO findById(Long id){
        Category category = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));

        return new CategoryDTO(category);
    }
}
