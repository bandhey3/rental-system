package com.tsf.rentalsystem.controller.property;

import com.tsf.rentalsystem.controller.BaseController;
import com.tsf.rentalsystem.dto.request.property.*;
import com.tsf.rentalsystem.dto.response.property.*;
import com.tsf.rentalsystem.repository.UserRepository;
import com.tsf.rentalsystem.service.property.PropertyService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/properties")
public class PropertyController extends BaseController {

    private final PropertyService propertyService;

    public PropertyController(UserRepository userRepository, PropertyService propertyService) {
        super(userRepository);
        this.propertyService = propertyService;
    }

    @PostMapping
    public ResponseEntity<PropertyResponse> create(
            @AuthenticationPrincipal UserDetails ud,
            @Valid @RequestBody CreatePropertyRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(propertyService.create(resolveUserId(ud), request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PropertyResponse> update(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails ud,
            @RequestBody UpdatePropertyRequest request) {
        return ResponseEntity.ok(propertyService.update(id, resolveUserId(ud), request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> delete(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails ud) {
        propertyService.delete(id, resolveUserId(ud));
        return ResponseEntity.ok(Map.of("message", "Property deleted."));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PropertyDetailResponse> getById(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails ud) {
        Long userId = ud != null ? resolveUserId(ud) : null;
        return ResponseEntity.ok(propertyService.getById(id, userId));
    }

    @GetMapping("/my-listings")
    public ResponseEntity<PropertyListResponse> myListings(
            @AuthenticationPrincipal UserDetails ud,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return ResponseEntity.ok(propertyService.getByLandlord(resolveUserId(ud), page, size));
    }

    @GetMapping("/search")
    public ResponseEntity<PropertyListResponse> search(PropertySearchRequest request) {
        return ResponseEntity.ok(propertyService.search(request));
    }

    @GetMapping("/filter")
    public ResponseEntity<PropertyListResponse> filter(PropertyFilterRequest request) {
        return ResponseEntity.ok(propertyService.filter(request));
    }

    @PostMapping("/{id}/images")
    public ResponseEntity<PropertyImageResponse> uploadImage(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails ud,
            @RequestParam("file") MultipartFile file,
            @RequestParam(defaultValue = "false") boolean primary,
            @RequestParam(defaultValue = "0") int order) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(propertyService.uploadImage(id, resolveUserId(ud), file, primary, order));
    }

    @DeleteMapping("/images/{imageId}")
    public ResponseEntity<Map<String, String>> deleteImage(
            @PathVariable Long imageId,
            @AuthenticationPrincipal UserDetails ud) {
        propertyService.deleteImage(imageId, resolveUserId(ud));
        return ResponseEntity.ok(Map.of("message", "Image deleted."));
    }

    @PostMapping("/{id}/amenities")
    public ResponseEntity<PropertyAmenityResponse> addAmenity(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails ud,
            @Valid @RequestBody AddAmenityRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(propertyService.addAmenity(id, resolveUserId(ud), request));
    }

    @DeleteMapping("/amenities/{amenityId}")
    public ResponseEntity<Map<String, String>> deleteAmenity(
            @PathVariable Long amenityId,
            @AuthenticationPrincipal UserDetails ud) {
        propertyService.deleteAmenity(amenityId, resolveUserId(ud));
        return ResponseEntity.ok(Map.of("message", "Amenity deleted."));
    }

    @PostMapping("/save")
    public ResponseEntity<SavedPropertyResponse> saveProperty(
            @AuthenticationPrincipal UserDetails ud,
            @Valid @RequestBody SavePropertyRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(propertyService.saveProperty(resolveUserId(ud), request));
    }

    @DeleteMapping("/save/{propertyId}")
    public ResponseEntity<Map<String, String>> unsaveProperty(
            @PathVariable Long propertyId,
            @AuthenticationPrincipal UserDetails ud) {
        propertyService.unsaveProperty(resolveUserId(ud), propertyId);
        return ResponseEntity.ok(Map.of("message", "Property removed from saved list."));
    }

    @GetMapping("/saved")
    public ResponseEntity<PropertyListResponse> getSaved(@AuthenticationPrincipal UserDetails ud) {
        return ResponseEntity.ok(propertyService.getSavedProperties(resolveUserId(ud)));
    }

    @PostMapping("/{id}/submit-review")
    public ResponseEntity<Map<String, String>> submitForReview(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails ud) {
        propertyService.submitForReview(id, resolveUserId(ud));
        return ResponseEntity.ok(Map.of("message", "Property submitted for review."));
    }
}
