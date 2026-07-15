package com.lms.library_management_system.controller;


import com.lms.library_management_system.entity.Role;
import com.lms.library_management_system.service.RoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/roles")
@RequiredArgsConstructor
public class RoleController {

    private final RoleService roleService;

    // Create Role
    @PostMapping
    public ResponseEntity<Role> createRole(@RequestBody Role role) {

        Role savedRole = roleService.createRole(role);

        return new ResponseEntity<>(savedRole, HttpStatus.CREATED);
    }

    // Get All Roles
    @GetMapping
    public ResponseEntity<List<Role>> getAllRoles() {

        List<Role> roles = roleService.getAllRoles();

        return ResponseEntity.ok(roles);
    }

    // Get Role By Id
    @GetMapping("/{id}")
    public ResponseEntity<Role> getRoleById(@PathVariable Long id) {

        Role role = roleService.getRoleById(id);

        return ResponseEntity.ok(role);
    }

    // Update Role
    @PutMapping("/{id}")
    public ResponseEntity<Role> updateRole(
            @PathVariable Long id,
            @RequestBody Role role) {

        Role updatedRole = roleService.updateRole(id, role);

        return ResponseEntity.ok(updatedRole);
    }

    // Delete Role
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteRole(@PathVariable Long id) {

        roleService.deleteRole(id);

        return ResponseEntity.ok("Role deleted successfully.");
    }
}