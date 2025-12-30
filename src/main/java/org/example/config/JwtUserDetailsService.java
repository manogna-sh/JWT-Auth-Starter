package org.example.config;

import org.springframework.security.core.userdetails.UserDetails;

public interface JwtUserDetailsService {

    UserDetails loadUserByUsername(String username);
}
