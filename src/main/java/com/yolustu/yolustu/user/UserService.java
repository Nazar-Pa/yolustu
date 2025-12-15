package com.yolustu.yolustu.user;

import com.yolustu.yolustu.exception.OperationNotPermittedException;
import com.yolustu.yolustu.file.FileStorageService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.Objects;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final FileStorageService fileStorageService;

    public void uploadProfilePicture(MultipartFile file, Authentication connectedUser, Integer userId) {
        User user = ((User) connectedUser.getPrincipal());
        if (!Objects.equals(user.getId(), userId)) {
            throw new OperationNotPermittedException("Operation not allowed");
        }
        var userPicture = fileStorageService.saveFile(file, user.getId());
        user.setProfilePhoto(userPicture);
        userRepository.save(user);
    }
}
