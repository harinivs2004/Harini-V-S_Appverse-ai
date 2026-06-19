package com.wipro.service;
 
import com.wipro.dto.DownloadDTO;
import com.wipro.entity.*;
import com.wipro.repository.AppRepository;
import com.wipro.repository.DownloadRepository;
import com.wipro.repository.UserRepository;
import com.wipro.service.impl.DownloadServiceImpl;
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
public class DownloadServiceImplTest {
 
    @Mock
    private DownloadRepository downloadRepository;
 
    @Mock
    private UserRepository userRepository;
 
    @Mock
    private AppRepository appRepository;
 
    @InjectMocks
    private DownloadServiceImpl downloadService;
 
    private User testUser;
    private App testApp;
    private Download testDownload;
 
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
        testApp.setTotalDownloads(5L);
        testApp.setDeveloper(developer);
        testApp.setCategory(category);
 
        testDownload = new Download();
        testDownload.setId(1L);
        testDownload.setDownloadedAt(LocalDateTime.now());
        testDownload.setUser(testUser);
        testDownload.setApp(testApp);
    }
 
    @Test
    void testDownloadApp_Success() {
       
        when(userRepository.findById(1L))
            .thenReturn(Optional.of(testUser));
        when(appRepository.findById(1L))
            .thenReturn(Optional.of(testApp));
        when(appRepository.save(any(App.class)))
            .thenReturn(testApp);
        when(downloadRepository.save(any(Download.class)))
            .thenReturn(testDownload);
 
  
        DownloadDTO result = downloadService.downloadApp(1L, 1L);
 

        assertNotNull(result);
        assertEquals(1L, result.getUserId());
        assertEquals(1L, result.getAppId());
        
        verify(appRepository, times(1)).save(any(App.class));
    }
}