package ru.itmentor.spring.boot_security.demo.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.itmentor.spring.boot_security.demo.entities.Role;
import ru.itmentor.spring.boot_security.demo.repository.RoleRepository;

import java.util.List;


@Service
@Transactional
@RequiredArgsConstructor
public class RoleService {

    private final RoleRepository roleRepository;

    public List<Role> findAll() {
        return roleRepository.findAll();
    }

    public Role findById(Long id) {
        return roleRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Role not found"));
    }

    public Role findByName(String name) {
        return roleRepository.findByName(name)
                .orElseThrow(()->new RuntimeException("Role not found"));
    }

    public Role save(Role role) {
        return roleRepository.save(role);
    }
}
