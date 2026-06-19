package com.wipro.service;
 
import com.wipro.dto.CategoryDTO;
import com.wipro.entity.Category;
import com.wipro.exception.ResourceNotFoundException;
import com.wipro.repository.CategoryRepository;
import com.wipro.service.impl.CategoryServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
 
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
 
@ExtendWith(MockitoExtension.class)
public class CategoryServiceImplTest {
 
    @Mock
    private CategoryRepository categoryRepository;
 
    @InjectMocks
    private CategoryServiceImpl categoryService;
 
    private Category testCategory;
    private CategoryDTO testCategoryDTO;
 
    @BeforeEach
    void setUp() {
        testCategory = new Category();
        testCategory.setId(1L);
        testCategory.setName("Games");
        testCategory.setDescription("Mobile gaming apps");
 
        testCategoryDTO = new CategoryDTO();
        testCategoryDTO.setName("Games");
        testCategoryDTO.setDescription("Mobile gaming apps");
    }
 
    @Test
    void testCreateCategory_Success() {
       
        when(categoryRepository.save(any(Category.class)))
            .thenReturn(testCategory);
 
      
        CategoryDTO result = categoryService.createCategory(testCategoryDTO);
 
        
        assertNotNull(result);
        assertEquals("Games", result.getName());
        assertEquals("Mobile gaming apps", result.getDescription());
        verify(categoryRepository, times(1)).save(any(Category.class));
    }
}