package com.tsf.rentalsystem.dto.request.user;

import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

@Data
public class UploadAvatarRequest {
    private MultipartFile avatar;
}
