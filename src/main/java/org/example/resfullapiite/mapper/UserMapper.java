package org.example.resfullapiite.mapper;


import org.example.resfullapiite.dto.authdto.RegisterResponse;
import org.example.resfullapiite.dto.userDto.UserRequest;
import org.example.resfullapiite.dto.userDto.UserResponse;
import org.example.resfullapiite.entity.User;
import org.keycloak.representations.idm.UserRepresentation;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "profileUrl", source = "profile.profileUrl")
    @Mapping(target="bio", source = "profile.bio")
    UserResponse toUserResponse(User user);
    User toUser(UserRequest request);



    RegisterResponse toRegisterResponse(UserRepresentation user);
    @Mapping(target = "firstName", source = "profile.firstName")
    @Mapping(target ="lastName", source = "profile.lastName")
    @Mapping(target = "biography" , source="profile.bio")
    @Mapping(target = "gender", source = "profile.gender")
    RegisterResponse toRegisterResponse(User user);
}