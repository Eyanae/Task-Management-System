package com.jtech.Task_Management.Repository;

import com.jtech.Task_Management.Model.Permission;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PermissionRepo extends JpaRepository<Permission, Long> {
}
