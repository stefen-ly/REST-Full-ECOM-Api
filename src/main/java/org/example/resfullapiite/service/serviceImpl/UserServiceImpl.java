package org.example.resfullapiite.service.serviceImpl;

import lombok.RequiredArgsConstructor;
import org.example.resfullapiite.dto.userDto.UserRequest;
import org.example.resfullapiite.dto.userDto.UserResponse;
import org.example.resfullapiite.entity.Profile;
import org.example.resfullapiite.exception.ResourceAlreadyExistException;
import org.example.resfullapiite.mapper.UserMapper;
import org.example.resfullapiite.repository.ProfileRepository;
import org.example.resfullapiite.repository.UserRepository;
import org.example.resfullapiite.service.UserService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserMapper userMapper;
    private final UserRepository userRepository;
    private final ProfileRepository profileRepository;

    @Override
    public UserResponse createUser(UserRequest request) {

        var user = userMapper.toUser(request);
        var profile = new Profile();

        profile.setBio(request.bio());
        profile.setProfileUrl(request.profileUrl());
        // linked profile to user
        profile.setUser(user);
        user.setProfile(profile);

        return userMapper.toUserResponse(userRepository.save(user));
    }

    @Override
    public List<UserResponse> getAllUsers() {
        return userRepository.findAll()
                .stream().map(userMapper::toUserResponse)
                .toList();
    }

    @Override
    public UserResponse getUserByKeycloakId(String keycloakId) {
        return userMapper.toUserResponse(userRepository.findByKeycloakId(keycloakId).orElseThrow(
                ()-> new NoSuchElementException("user not found with id: " + keycloakId)
        ));
    }
}
