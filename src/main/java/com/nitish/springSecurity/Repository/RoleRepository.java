package com.nitish.springSecurity.Repository;

import com.nitish.springSecurity.model.AppRole;
import com.nitish.springSecurity.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByRoleName(AppRole appRole);
}
