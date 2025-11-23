package com.example.SpringSecurityAdv.repositories;

import com.example.SpringSecurityAdv.entities.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Role findByName(String name);
}
