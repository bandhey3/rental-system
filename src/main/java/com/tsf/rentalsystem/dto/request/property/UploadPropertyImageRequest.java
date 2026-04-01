package com.tsf.rentalsystem.dto.request.property;

import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

@Data
public class UploadPropertyImageRequest {
    private MultipartFile image;
    private boolean primary;
    private int displayOrder;
}
