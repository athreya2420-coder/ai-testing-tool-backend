package com.tela.ai_testing_tool.domain.repository;

import com.tela.ai_testing_tool.domain.entity.Requirement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RequirementRepository extends JpaRepository<Requirement, Long> {
}
