package ru.itmentor.spring.boot_security.demo.service;


import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.itmentor.spring.boot_security.demo.entities.Role;

import ru.itmentor.spring.boot_security.demo.entities.User;
import ru.itmentor.spring.boot_security.demo.repository.RoleRepository;

import java.util.HashSet;
import java.util.List;

import java.util.Set;

@RequiredArgsConstructor
@Service
@Transactional
public class UserService {

    private final DAO dao;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;


    public List<User> findAll(){
        return dao.findAll();
    }

    public List<Role> findAllRoles(){
        return roleRepository.findAll();
    }

    public User findById(Long id) {
        return dao.findById(id);
    }

    public User findByUserName(String username){
        return dao.findByUsername(username);
    }

    public void save(User user){
        dao.save(user);
    }

    public void update(User user){
        dao.update(user);
    }

    public void delete(Long id){
        dao.delete(id);
    }

    public void saveWithRoles(User user, List<Long> roleIds) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        Set<Role> roles;

        if (roleIds == null || roleIds.isEmpty()) {
            Role userRole = roleRepository.findByName("ROLE_USER")
                    .orElseThrow();
            roles = Set.of(userRole);
        } else {
            roles = new HashSet<>(roleRepository.findAllById(roleIds));
        }

        user.setRoles(roles);
        dao.save(user);
    }

    public void updateWithRoles( User user, List<Long> roleIds){
        User existing = dao.findById(user.getId());

        existing.setUsername(user.getUsername());
        existing.setEmail(user.getEmail());

        if (user.getPassword() != null && !user.getPassword().isBlank()) {
            existing.setPassword(passwordEncoder.encode(user.getPassword()));
        }

        Set<Role> roles = new HashSet<>(roleRepository.findAllById(roleIds == null ? List.of() : roleIds));
        existing.setRoles(roles);

        dao.update(existing);
    }
}

