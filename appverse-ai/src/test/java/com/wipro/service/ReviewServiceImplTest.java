package com.wipro.service;
 
import com.wipro.dto.ReviewDTO;
import com.wipro.entity.*;
import com.wipro.repository.AppRepository;
import com.wipro.repository.ReviewRepository;
import com.wipro.repository.UserRepository;
import com.wipro.service.impl.ReviewServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
 
import java.time.LocalDateTime;
import java.util.Optional;
 
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
 
@ExtendWith(MockitoExtension.class)
public class ReviewServiceImplTest {
 
    @Mock
    private ReviewRepository reviewRepository;
 
    @Mock
    private UserRepository userRepository;
 
    @Mock
    private AppRepository appRepository;
 
    @InjectMocks
    private ReviewServiceImpl reviewService;
 
    private User testUser;
    private App testApp;
    private Review testReview;
    private ReviewDTO testReviewDTO;
 
    @BeforeEach
    void setUp() {
        testUser = new User();
        testUser.setId(1L);
        testUser.setName("Mary User");
        testUser.setRole(User.Role.USER);
 
        User developer = new User();
        developer.setId(2L);
        developer.setRole(User.Role.DEVELOPER);
 
        Category category = new Category();
        category.setId(1L);
        category.setName("Games");
 
        testApp = new App();
        testApp.setId(1L);
        testApp.setName("Super Runner");
        testApp.setDeveloper(developer);
        testApp.setCategory(category);
 
        testReview = new Review();
        testReview.setId(1L);
        testReview.setComment("This app is amazing and excellent!");
        testReview.setRating(5);
        testReview.setReviewDate(LocalDateTime.now());
        testReview.setSentiment("POSITIVE");
        testReview.setUser(testUser);
        testReview.setApp(testApp);
 
        testReviewDTO = new ReviewDTO();
        testReviewDTO.setComment("This app is amazing and excellent!");
        testReviewDTO.setRating(5);
        testReviewDTO.setUserId(1L);
        testReviewDTO.setAppId(1L);
    }
 
    @Test
    void testCreateReview_WithPositiveSentiment() {
       
        when(userRepository.findById(1L))
            .thenReturn(Optional.of(testUser));
        when(appRepository.findById(1L))
            .thenReturn(Optional.of(testApp));
        when(reviewRepository.save(any(Review.class)))
            .thenReturn(testReview);
 
        
        ReviewDTO result = reviewService.createReview(testReviewDTO);
 
      
        assertNotNull(result);
        assertEquals(5, result.getRating());
        assertEquals("This app is amazing and excellent!", result.getComment());
        assertEquals("POSITIVE", result.getSentiment());
    }
}