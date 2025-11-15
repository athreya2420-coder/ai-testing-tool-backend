package com.tela.ai_testing_tool.domain.repository;

import com.tela.ai_testing_tool.domain.entity.UserRole;
import com.tela.ai_testing_tool.domain.entity.UserRoleId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRoleRepository extends JpaRepository<UserRole, UserRoleId> {
}
