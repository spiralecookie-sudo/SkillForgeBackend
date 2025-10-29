package com.skillforge.backend.service.mapper;

import com.skillforge.backend.persistence.mapping.User;
import com.skillforge.backend.service.dto.UserDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {
    @Mapping(target = "teamName", source = "team.name")
    UserDto toDto(User user);

    // FIXME complete the mapping
    @Mapping(target = "creDate", ignore = true)
    @Mapping(target = "updDate", ignore = true)
    @Mapping(target = "userTrainings", ignore = true)
    @Mapping(target = "roles", ignore = true)
    @Mapping(target = "team", ignore = true)
    User toEntity(UserDto dto);
}
