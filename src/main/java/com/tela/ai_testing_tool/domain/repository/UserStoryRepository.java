package com.tela.ai_testing_tool.domain.repository;

import com.tela.ai_testing_tool.domain.entity.UserStory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserStoryRepository extends JpaRepository<UserStory, Long> {
}
