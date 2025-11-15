package com.tela.ai_testing_tool.domain.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "test_steps")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TestStep {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "test_case_id")
    private Long testCaseId;

    @Column(name = "step_order")
    private Integer stepOrder;

    @Column(columnDefinition = "text")
    private String action;

    @Column(columnDefinition = "text")
    private String expectedResult;

    @Column(name = "ai_generated")
    private Boolean aiGenerated = false;

    @Column(name = "created_at")
    private LocalDateTime createdAt;
}
