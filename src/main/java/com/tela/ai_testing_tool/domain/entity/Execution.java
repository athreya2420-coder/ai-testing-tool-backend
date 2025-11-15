package com.tela.ai_testing_tool.domain.entity;

import com.tela.ai_testing_tool.domain.enums.ExecutionType;
import com.tela.ai_testing_tool.domain.enums.ExecutionStatus;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "executions")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Execution {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "test_case_id")
    private Long testCaseId;

    @Column(name = "project_id")
    private Long projectId;

    @Column(name = "sprint_id")
    private Long sprintId;

    @Column(name = "executed_by")
    private Long executedBy;

    @Column(name = "started_at")
    private LocalDateTime startedAt;

    @Column(name = "finished_at")
    private LocalDateTime finishedAt;

    @Column(length = 50)
    private String status;

    @Enumerated(EnumType.STRING)
    private ExecutionType type;

    @Column(length = 100)
    private String environment;

    @Column(length = 100)
    private String browser;

    @Column(length = 100)
    private String os;

    @Column(length = 100)
    private String device;

    @Column(columnDefinition = "jsonb")
    private String metadata;
}
