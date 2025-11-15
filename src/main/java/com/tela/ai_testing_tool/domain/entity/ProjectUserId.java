package com.tela.ai_testing_tool.domain.entity;

import jakarta.persistence.Embeddable;
import lombok.*;

import java.io.Serializable;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProjectUserId implements Serializable {
    private Long projectId;
    private Long userId;
}
