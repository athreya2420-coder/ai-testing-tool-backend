package com.tela.ai_testing_tool.domain.repository;

import com.tela.ai_testing_tool.domain.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {
}
