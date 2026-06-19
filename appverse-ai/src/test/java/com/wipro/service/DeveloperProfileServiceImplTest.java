package com.wipro.service;
 
import com.wipro.dto.DeveloperProfileDTO;
import com.wipro.entity.DeveloperProfile;
import com.wipro.entity.User;
import com.wipro.exception.ResourceNotFoundException;
import com.wipro.repository.DeveloperProfileRepository;
import com.wipro.repository.UserRepository;
import com.wipro.service.impl.DeveloperProfileServiceImpl;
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
public class DeveloperProfileServiceImplTest {
 
    @Mock
    private DeveloperProfileRepository developerProfileRepository;
 
    @Mock
    private UserRepository userRepository;
 
    @InjectMocks
    private DeveloperProfileServiceImpl developerProfileService;
 
    private User testDeveloper;
    private DeveloperProfile testProfile;
    private DeveloperProfileDTO testProfileDTO;
 
    @BeforeEach
    void setUp() {
        testDeveloper = new User();
        testDeveloper.setId(1L);
        testDeveloper.setName("John Developer");
        testDeveloper.setRole(User.Role.DEVELOPER);
 
        testProfile = new DeveloperProfile();
        testProfile.setId(1L);
        testProfile.setCompanyName("Tech Corp");
        testProfile.setWebsite("https://techcorp.com");
        testProfile.setBio("We build amazing apps");
        testProfile.setUser(testDeveloper);
 
        testProfileDTO = new DeveloperProfileDTO();
        testProfileDTO.setCompanyName("Tech Corp");
        testProfileDTO.setWebsite("https://techcorp.com");
        testProfileDTO.setBio("We build amazing apps");
        testProfileDTO.setUserId(1L);
    }
 
    @Test
    void testCreateProfile_Success() {
        
        when(userRepository.findById(1L))
            .thenReturn(Optional.of(testDeveloper));
        when(developerProfileRepository.save(any(DeveloperProfile.class)))
            .thenReturn(testProfile);
 
        
        DeveloperProfileDTO result =
            developerProfileService.createProfile(testProfileDTO);
 
    
        assertNotNull(result);
        assertEquals("Tech Corp", result.getCompanyName());
        assertEquals("https://techcorp.com", result.getWebsite());
        assertEquals("We build amazing apps", result.getBio());
        assertEquals(1L, result.getUserId());
    }
}