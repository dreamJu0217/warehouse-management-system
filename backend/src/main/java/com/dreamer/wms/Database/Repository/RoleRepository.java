package com.dreamer.wms.Database.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

import com.dreamer.wms.Database.Model.Role;

public interface RoleRepository extends JpaRepository<Role, Long> 
{
    Optional<Role> findByRoleName(String roleName);
}
