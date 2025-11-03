package com.nutech.renaldyhidayatt.simsppob.service.impl;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.nutech.renaldyhidayatt.simsppob.models.user.User;
import com.nutech.renaldyhidayatt.simsppob.repository.user.UserRepository;
import com.nutech.renaldyhidayatt.simsppob.security.UserDetailsImpl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class UserDetailImplService implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    @Transactional
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByEmail(username)
                .orElseThrow(() -> new UsernameNotFoundException("User Not Found with email"));

        return UserDetailsImpl.build(user);
    }
}