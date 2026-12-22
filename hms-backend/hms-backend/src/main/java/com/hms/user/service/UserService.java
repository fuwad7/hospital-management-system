package com.hms.user.service;

import com.hms.branch.entity.Branch;
import com.hms.branch.repository.BranchRepository;
import com.hms.role.entity.Role;
import com.hms.role.repository.RoleRepository;
import com.hms.user.dto.UserRequest;
import com.hms.user.dto.UserResponse;
import com.hms.user.entity.User;
import com.hms.user.repository.UserRepository;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@Transactional
public class UserService {

    private final UserRepository userRepository;
    private final BranchRepository branchRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(
            UserRepository userRepository,
            BranchRepository branchRepository,
            RoleRepository roleRepository,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.branchRepository = branchRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    private UserResponse mapToResponse(User user) {

        Long branchId = user.getBranch() != null
                ? user.getBranch().getId() : null;

        String branchName = user.getBranch() != null
                ? user.getBranch().getName() : null;

        Set<String> roleNames = new HashSet<>();

        if (user.getRoles() != null) {
            user.getRoles().forEach(role ->
                    roleNames.add(role.getName()));
        }

        return new UserResponse(
                user.getId(),
                branchId,
                branchName,
                user.getFullName(),
                user.getUsername(),
                user.getEmail(),
                user.getActive(),
                roleNames,
                user.getCreatedAt()
        );
    }

    private Set<Role> getRoles(Set<Long> roleIds) {

        if (roleIds == null || roleIds.isEmpty()) {
            return new HashSet<>();
        }

        List<Role> roles = roleRepository.findAllById(roleIds);

        if (roles.size() != roleIds.size()) {
            throw new RuntimeException("One or more Role IDs are invalid");
        }

        return new HashSet<>(roles);
    }

    @Transactional(readOnly = true)
    public List<UserResponse> getAllUsers() {

        return userRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public UserResponse getUserById(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("User not found: " + id));

        return mapToResponse(user);
    }

    public UserResponse createUser(UserRequest request) {

        if (userRepository.existsByUsername(request.username())) {
            throw new RuntimeException("Username already exists");
        }

        if (userRepository.existsByEmail(request.email())) {
            throw new RuntimeException("Email already exists");
        }

        User user = new User();

        user.setFullName(request.fullName());
        user.setUsername(request.username());
        user.setEmail(request.email());

        user.setPassword(
                passwordEncoder.encode(request.password()));

        user.setActive(true);

        if (request.branchId() != null) {

            Branch branch = branchRepository.findById(
                            request.branchId())
                    .orElseThrow(() ->
                            new RuntimeException("Branch not found"));

            user.setBranch(branch);
        }

        user.setRoles(getRoles(request.roleIds()));

        User savedUser = userRepository.save(user);

        return mapToResponse(savedUser);
    }

    public UserResponse updateUser(Long id, UserRequest request) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("User not found: " + id));

        userRepository.findByUsername(request.username())
                .filter(existing ->
                        !existing.getId().equals(id))
                .ifPresent(existing -> {
                    throw new RuntimeException("Username already exists");
                });

        userRepository.findByEmail(request.email())
                .filter(existing ->
                        !existing.getId().equals(id))
                .ifPresent(existing -> {
                    throw new RuntimeException("Email already exists");
                });

        user.setFullName(request.fullName());
        user.setUsername(request.username());
        user.setEmail(request.email());

        if (request.password() != null
                && !request.password().isBlank()) {
            user.setPassword(
                    passwordEncoder.encode(request.password()));
        }

        if (request.branchId() == null) {
            user.setBranch(null);
        } else {
            Branch branch = branchRepository.findById(
                            request.branchId())
                    .orElseThrow(() ->
                            new RuntimeException("Branch not found"));

            user.setBranch(branch);
        }

        user.setRoles(getRoles(request.roleIds()));

        return mapToResponse(userRepository.save(user));
    }

    public UserResponse deactivateUser(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("User not found: " + id));

        user.setActive(false);

        return mapToResponse(userRepository.save(user));
    }
}