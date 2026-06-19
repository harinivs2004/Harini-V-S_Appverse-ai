package com.wipro.service;
 
import com.wipro.dto.AppVersionDTO;
import com.wipro.entity.App;
import com.wipro.entity.AppVersion;
import com.wipro.entity.Category;
import com.wipro.entity.User;
import com.wipro.exception.ResourceNotFoundException;
import com.wipro.repository.AppRepository;
import com.wipro.repository.AppVersionRepository;
import com.wipro.service.impl.AppVersionServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
 
import java.util.Optional;
 
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
 
@ExtendWith(MockitoExtension.class)
public class AppVersionServiceImplTest {
 
    @Mock
    private AppVersionRepository appVersionRepository;
 
    @Mock
    private AppRepository appRepository;
 
    @InjectMocks
    private AppVersionServiceImpl appVersionService;
 
    private App testApp;
    private AppVersion testVersion;
    private AppVersionDTO testVersionDTO;
 
    @BeforeEach
    void setUp() {
        User developer = new User();
        developer.setId(1L);
        developer.setRole(User.Role.DEVELOPER);
 
        Category category = new Category();
        category.setId(1L);
 
        testApp = new App();
        testApp.setId(1L);
        testApp.setName("Super Runner");
        testApp.setDeveloper(developer);
        testApp.setCategory(category);
 
        testVersion = new AppVersion();
        testVersion.setId(1L);
        testVersion.setVersionName("2.0.0");
        testVersion.setReleaseNotes("Bug fixes and improvements");
        testVersion.setApp(testApp);
 
        testVersionDTO = new AppVersionDTO();
        testVersionDTO.setVersionName("2.0.0");
        testVersionDTO.setReleaseNotes("Bug fixes and improvements");
        testVersionDTO.setAppId(1L);
    }
 
    @Test
    void testCreateAppVersion_Success() {
       
        when(appRepository.findById(1L))
            .thenReturn(Optional.of(testApp));
        when(appVersionRepository.save(any(AppVersion.class)))
            .thenReturn(testVersion);
 
        
        AppVersionDTO result = appVersionService.createAppVersion(testVersionDTO);
 
        
        assertNotNull(result);
        assertEquals("2.0.0", result.getVersionName());
        assertEquals("Bug fixes and improvements", result.getReleaseNotes());
        assertEquals(1L, result.getAppId());
    }
}