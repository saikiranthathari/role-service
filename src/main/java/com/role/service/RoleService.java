package com.role.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.role.CustomeExceptions.RoleNotFoundException;
import com.role.model.Role;
import com.role.repo.RoleRepository;

@Service
public class RoleService implements RoleInterface {

    @Autowired
    private RoleRepository roleRepository;

    @Override
    public List<Role> getAllRoles() {
        return roleRepository.findAll();
    }

    @Override
    public Role creatRole(Role role) {
        return roleRepository.save(role);
    }

    @Override
    public Role updaRole(Long id, Role role) {
        Optional<Role> response = roleRepository.findById(id);
        response.get().setName(role.getName());
        response.get().setDescription(role.getDescription());
        return roleRepository.save(response.get());
    }

    @Override
    public Role getRoleById(long id) {
        return roleRepository.findById(id)
                .orElseThrow(() -> new RoleNotFoundException("Role not found for id : " + id));
    }

}
