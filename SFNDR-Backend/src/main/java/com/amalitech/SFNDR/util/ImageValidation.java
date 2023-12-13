package com.amalitech.SFNDR.util;

import com.amalitech.SFNDR.exception.FileHandlingException;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.util.Arrays;
import java.util.List;

/**
 * Image validation class
 */
@Component

public class ImageValidation {

    private static final List<String> allowedExtensions= Arrays.asList(".jpg",".jpeg",".png",".gif");


    /**
     *Image Validation method to check if the file being uploaded meets the
     *requirements.
     *@param file image file to be uploaded
     *@return true if file is valid
     */
    public static void validateImageFile(MultipartFile file) {
        if (file.isEmpty() || file == null || file.getSize() > 2 * 1024 * 1024 || !file.getContentType().startsWith("image/") || !isAllowedImageExtension(file.getOriginalFilename())) {
            throw new FileHandlingException("Invalid image file");
        }
    }

    /**
     * Method to check if image file extension is allowed
     * @param filename name of image file to be uploaded
     * @return true if file has the allowed image extension or false if file image extension is not allowed
     */
    private static boolean isAllowedImageExtension(String filename){

        String fileExtension=filename.substring(filename.lastIndexOf(".")).toLowerCase();

        return allowedExtensions.contains(fileExtension);
    }
}
