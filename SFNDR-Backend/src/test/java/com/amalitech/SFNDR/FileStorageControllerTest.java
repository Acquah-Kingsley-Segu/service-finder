package com.amalitech.SFNDR;

import com.amalitech.SFNDR.exception.FileHandlingException;
import com.amalitech.SFNDR.service.FileStorageService;
import com.amalitech.SFNDR.util.ImageValidation;
import com.amalitech.SFNDR.controller.*;
import com.amalitech.SFNDR.entity.ApiResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

public class FileStorageControllerTest {
    private MockMvc mockMvc;
    @InjectMocks
    private FileStorageController fileStorageController;

    @Mock
    private FileStorageService fileStorageService;
    @Mock
    private ImageValidation imageValidation;

    @Mock
    private FileHandlingException  fileHandlingException;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(fileStorageController).build();
    }

    @Test
    public void testUploadValidImageFile() throws Exception {
        MockMultipartFile file = new MockMultipartFile(
                "file", "test.jpg", MediaType.IMAGE_JPEG_VALUE, "Test Image Content".getBytes()
        );

        ApiResponse<String> apiResponse = new ApiResponse<>("success", "https://example.com/image.jpg");

        //return uploaded whe the filestorage service called is able to upload the required image file
//        doReturn("Uploaded").when(fileStorageService).uploadFile(file);

        doReturn(apiResponse).when(fileStorageService).uploadFile(file);

        mockMvc.perform(multipart("/api/v1/UploadImage").file(file))
                .andExpect(status().isOk());
    }


}
