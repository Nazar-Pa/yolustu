package com.yolustu.yolustu.user;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("users")
@RequiredArgsConstructor
@Tag(name = "User")
public class UserController {
    private final UserService userService;

    @PostMapping(value = "/profile/{user-id}", consumes = "multipart/form-data")
    public ResponseEntity<?> uploadUserProfilePicture(
            @PathVariable("user-id") Integer userId,
            @Parameter()
            @RequestPart("file") MultipartFile file,
            Authentication connectedUser
    ) {
        userService.uploadProfilePicture(file, connectedUser, userId);
        return ResponseEntity.accepted().build();
    }
}
