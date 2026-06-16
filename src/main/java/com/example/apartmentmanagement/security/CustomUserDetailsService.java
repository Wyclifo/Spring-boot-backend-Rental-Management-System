package com.example.apartmentmanagement.security;


import com.example.apartmentmanagement.model.RolePermission;
import com.example.apartmentmanagement.model.User;
import com.example.apartmentmanagement.repository.UserRepository;
import org.jspecify.annotations.NonNull;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    public CustomUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email)
            throws UsernameNotFoundException {

        User user = userRepository.findByEmailWithRolesAndPermissions(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        return new CustomUserDetails(user);
    }

    private Collection<? extends GrantedAuthority>
    getAuthorities(User user) {

        Set<GrantedAuthority> authorities =
                new HashSet<>();

        if(user.getRoles() == null) {
            return authorities;
        }

        user.getRoles().forEach(role -> {

            authorities.add(
                    new SimpleGrantedAuthority(
                             role.getName()
                    )
            );

            if(role.getRolePermissions() != null){

                for (RolePermission rolePermission : role.getRolePermissions()) {
                    authorities.add(
                            new SimpleGrantedAuthority(
                                    rolePermission
                                            .getPermission()
                                            .getName()
                            )
                    );
                }
            }
        });

        return authorities;
    }
}