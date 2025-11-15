package com.tela.ai_testing_tool.domain.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "test_data")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TestData {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "test_step_id")
    private Long testStepId;

    @Column(length = 150)
    private String name;

    @Column(columnDefinition = "text")
    private String data;

    @Column(name = "created_at")
    private LocalDateTime createdAt;
}
