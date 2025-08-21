package com.shteydle.top.reviews.security;
import com.shteydle.top.reviews.entity.Role;
import com.shteydle.top.reviews.entity.User;
import lombok.Data;
import org.springframework.security.crypto.password.PasswordEncoder;

@Data
public class RegistrationForm {
    private String username;
    private String password;
    private String fullName;
    private String email;

    public User toUser(PasswordEncoder passwordEncoder) {
        return new User(null, username, passwordEncoder.encode(password), fullName, email, Role.USER);
    }
}
