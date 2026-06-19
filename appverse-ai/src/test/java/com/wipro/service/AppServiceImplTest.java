package com.wipro.service;
 
import com.wipro.dto.AppDTO;
import com.wipro.entity.App;
import com.wipro.entity.Category;
import com.wipro.entity.User;
import com.wipro.exception.ResourceNotFoundException;
import com.wipro.repository.AppRepository;
import com.wipro.repository.CategoryRepository;
import com.wipro.repository.UserRepository;
import com.wipro.service.impl.AppServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
 
import java.util.Optional;
 
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
 
@ExtendWith(MockitoExtension.class)
public class AppServiceImplTest {
 
    @Mock
    private AppRepository appRepository;
 
    @Mock
    private UserRepository userRepository;
 
    @Mock
    private CategoryRepository categoryRepository;
 
    @InjectMocks
    private AppServiceImpl appService;
 
    private App testApp;
    private AppDTO testAppDTO;
    private User testDeveloper;
    private Category testCategory;
 
    @BeforeEach
    void setUp() {
        testDeveloper = new User();
        testDeveloper.setId(1L);
        testDeveloper.setName("John Developer");
        testDeveloper.setRole(User.Role.DEVELOPER);
 
        testCategory = new Category();
        testCategory.setId(1L);
        testCategory.setName("Games");
 
        testApp = new App();
        testApp.setId(1L);
        testApp.setName("Super Runner");
        testApp.setDescription("A fun running game");
        testApp.setDeveloper(testDeveloper);
        testApp.setCategory(testCategory);
 
        testAppDTO = new AppDTO();
        testAppDTO.setName("Super Runner");
        testAppDTO.setDescription("A fun running game");
        testAppDTO.setDeveloperId(1L);
        testAppDTO.setCategoryId(1L);
    }
 
    @Test
    void testGetAppById_Success() {
        
        when(appRepository.findById(1L)).thenReturn(Optional.of(testApp));
 

        AppDTO result = appService.getAppById(1L);
 
     
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Super Runner", result.getName());
        assertEquals(1L, result.getDeveloperId());
        assertEquals(1L, result.getCategoryId());
    }
}