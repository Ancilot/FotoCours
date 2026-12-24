package ru.group.foto.controller;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.group.foto.dto.RegisterResponseDto;
import ru.group.foto.dto.UpdateProfileRequestDto;
import ru.group.foto.service.UserProfileService;

@RestController
@RequestMapping("/api/users")
public class UserProfileController {

    private final UserProfileService userProfileService;

    public UserProfileController(UserProfileService userProfileService) {
        this.userProfileService = userProfileService;
    }

    @PutMapping("/{id}/profile")
    public RegisterResponseDto updateProfile(
            @PathVariable Integer id,
            @RequestBody UpdateProfileRequestDto request
    ) {
        return userProfileService.updateProfile(id, request);
    }
}