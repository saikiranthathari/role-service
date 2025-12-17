package com.role.service;

import java.util.List;

import com.role.model.Role;

public interface RoleInterface {

    // get all roles
    List<Role> getAllRoles();

    // get role by id
    Role getRoleById(long id);

    // create new role
    Role creatRole(Role role);

    // update role
    Role updaRole(Long id, Role role);
}
