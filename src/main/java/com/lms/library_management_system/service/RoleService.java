package com.lms.library_management_system.service;

import com.lms.library_management_system.entity.Role;

import java.util.List;

public interface RoleService {

    Role createRole(Role role);

    List<Role> getAllRoles();

    Role getRoleById(Long id);

    Role updateRole(Long id, Role role);

    void deleteRole(Long id);
}