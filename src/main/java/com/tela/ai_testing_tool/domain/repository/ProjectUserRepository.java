package com.tela.ai_testing_tool.domain.repository;

import com.tela.ai_testing_tool.domain.entity.ProjectUser;
import com.tela.ai_testing_tool.domain.entity.ProjectUserId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProjectUserRepository extends JpaRepository<ProjectUser, ProjectUserId> {
}
