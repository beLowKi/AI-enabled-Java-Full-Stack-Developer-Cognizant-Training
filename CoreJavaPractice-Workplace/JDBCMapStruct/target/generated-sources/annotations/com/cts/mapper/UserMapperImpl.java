package com.cts.mapper;

import com.cts.dto.UserDTO;
import com.cts.model.User;
import javax.annotation.processing.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-12-03T14:22:11-0600",
    comments = "version: 1.6.3, compiler: Eclipse JDT (IDE) 3.46.100.v20260826-1225, environment: Java 25.0.4.1 (Eclipse Adoptium)"
)
public class UserMapperImpl implements UserMapper {

    @Override
    public UserDTO toDto(User user) {
        if ( user == null ) {
            return null;
        }

        UserDTO userDTO = new UserDTO();

        userDTO.setUserId( user.getUserId() );
        userDTO.setFirstName( user.getFirstName() );
        userDTO.setLastName( user.getLastName() );
        userDTO.setEmail( user.getEmail() );

        return userDTO;
    }

    @Override
    public User toEntity(UserDTO udto) {
        if ( udto == null ) {
            return null;
        }

        int userId = 0;
        String firstName = null;
        String lastName = null;
        String email = null;

        userId = udto.getUserId();
        firstName = udto.getFirstName();
        lastName = udto.getLastName();
        email = udto.getEmail();

        User user = new User( userId, firstName, lastName, email );

        return user;
    }
}
