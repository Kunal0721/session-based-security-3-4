package com.security.simpleWorkSecurity.service;

import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.security.simpleWorkSecurity.entity.UserEntity;
import com.security.simpleWorkSecurity.repository.UserEntityRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

	private final UserEntityRepository repo;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

		UserEntity us = repo.findByUsername(username).orElseThrow(() -> new RuntimeException("User not found"));

		Set<GrantedAuthority> authorities = us.getRoles().stream().map((a) -> new SimpleGrantedAuthority(a.name()))
				.collect(Collectors.toSet());

		return new User(us.getUsername(), us.getPassword(), authorities);
	}

}
