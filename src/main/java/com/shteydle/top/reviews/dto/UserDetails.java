package com.shteydle.top.reviews.dto;

import com.shteydle.top.reviews.entity.Role;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.User;

import java.util.Collection;

@Getter
@Setter
public class UserDetails extends User {
    private String fullName;
    private String email;
    private Long id;
    /*private String username;
    private String password;
    private Role role;*/

    public UserDetails(String username, String password, Collection<? extends GrantedAuthority> authorities) {
        super(username, password, authorities);
    }
}
