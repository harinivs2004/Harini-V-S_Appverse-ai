package com.wipro.service;
 
import com.wipro.dto.RecommendationDTO;
import com.wipro.entity.*;
import com.wipro.exception.ResourceNotFoundException;
import com.wipro.repository.AppRepository;
import com.wipro.repository.RecommendationRepository;
import com.wipro.repository.UserRepository;
import com.wipro.service.impl.RecommendationServiceImpl;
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
public class RecommendationServiceImplTest {
 
    @Mock
    private RecommendationRepository recommendationRepository;
 
    @Mock
    private UserRepository userRepository;
 
    @Mock
    private AppRepository appRepository;
 
    @InjectMocks
    private RecommendationServiceImpl recommendationService;
 
    private User testUser;
    private App testApp;
    private Recommendation testRecommendation;
    private RecommendationDTO testRecommendationDTO;
 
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
 
        testApp = new App();
        testApp.setId(1L);
        testApp.setName("Super Runner");
        testApp.setDeveloper(developer);
        testApp.setCategory(category);
 
        testRecommendation = new Recommendation();
        testRecommendation.setId(1L);
        testRecommendation.setReason("Great game with smooth controls");
        testRecommendation.setScore(8.5);
        testRecommendation.setUser(testUser);
        testRecommendation.setApp(testApp);
 
        testRecommendationDTO = new RecommendationDTO();
        testRecommendationDTO.setReason("Great game with smooth controls");
        testRecommendationDTO.setScore(8.5);
        testRecommendationDTO.setUserId(1L);
        testRecommendationDTO.setAppId(1L);
    }
 
    @Test
    void testCreateRecommendation_Success() {
       
        when(userRepository.findById(1L))
            .thenReturn(Optional.of(testUser));
        when(appRepository.findById(1L))
            .thenReturn(Optional.of(testApp));
        when(recommendationRepository.save(any(Recommendation.class)))
            .thenReturn(testRecommendation);
 
     
        RecommendationDTO result =
            recommendationService.createRecommendation(testRecommendationDTO);
 
       
        assertNotNull(result);
        assertEquals("Great game with smooth controls", result.getReason());
        assertEquals(8.5, result.getScore());
        assertEquals(1L, result.getUserId());
        assertEquals(1L, result.getAppId());
    }
}
 