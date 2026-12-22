package com.hms.role.service;

import com.hms.role.entity.Role;
import com.hms.role.repository.RoleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class RoleService {

    private final RoleRepository roleRepository;

    public RoleService(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    @Transactional(readOnly = true)
    public List<Role> getAllRoles() {
        return roleRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Role getRoleById(Long id) {
        return roleRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Role not found with ID: " + id));
    }

    public Role createRole(Role role) {

        if (roleRepository.existsByName(role.getName())) {
            throw new RuntimeException("Role already exists");
        }

        return roleRepository.save(role);
    }

    public Role updateRole(Long id, Role updatedRole) {

        Role existingRole = getRoleById(id);

        roleRepository.findByName(updatedRole.getName())
                .filter(role -> !role.getId().equals(id))
                .ifPresent(role -> {
                    throw new RuntimeException("Role already exists");
                });

        existingRole.setName(updatedRole.getName());
        existingRole.setDescription(updatedRole.getDescription());

        return roleRepository.save(existingRole);
    }

    public void deleteRole(Long id) {
        Role role = getRoleById(id);
        roleRepository.delete(role);
    }
}
