package com.role.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.role.model.Role;
import com.role.service.RoleService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;;

@RestController
@RequestMapping("/api/roles")
public class RoleController {

    @Autowired
    private RoleService roleService;

    @GetMapping
    private ResponseEntity<List<Role>> getAllRoles() {
        return ResponseEntity.ok(roleService.getAllRoles());
    }

    @GetMapping("/{id}")
    private ResponseEntity<Role> getRoleById(@PathVariable("id") long id) {
        return ResponseEntity.ok(roleService.getRoleById(id));
    }

    @PostMapping
    private ResponseEntity<Role> createRole(@RequestBody Role role) {
        return ResponseEntity.status(HttpStatus.CREATED).body(roleService.creatRole(role));
    }

    @PutMapping("/{id}")
    private ResponseEntity<Role> updateRole(@PathVariable("id") Long id, @RequestBody Role role) {
        return ResponseEntity.ok(roleService.updaRole(id, role));
    }

}
