package com.amalitech.SFNDR.mapper;

import com.amalitech.SFNDR.dto.UserDto;
import com.amalitech.SFNDR.entity.User;
import org.mapstruct.*;
import org.mapstruct.factory.Mappers;

/**
 * Mapper interface for converting between {@link User} entities and {@link UserDto} DTOs.
 */
@Mapper(
        componentModel = "spring",
        nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface UserMapper {

    /**
     * Singleton instance of the {@link UserMapper} interface, created by MapStruct.
     */
    UserMapper INSTANCE = Mappers.getMapper(UserMapper.class);

    /**
     * Updates an existing {@link User} entity based on the properties of a {@link UserDto} DTO.
     * @param dto   The source {@link UserDto} DTO containing updated information.
     * @param user  The target {@link User} entity to be updated.
     */
    void updateUserFromDto(UserDto dto, @MappingTarget User user);

    /**
     * Converts a {@link User} entity to a {@link UserDto} DTO.
     * @param user The source {@link User} entity to be converted.
     * @return A {@link UserDto} DTO representing the converted information from the input entity.
     */
    UserDto toDto(User user);
}
