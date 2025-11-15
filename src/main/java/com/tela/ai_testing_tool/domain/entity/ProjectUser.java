package com.tela.ai_testing_tool.domain.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "project_user")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProjectUser {
    @EmbeddedId
    private ProjectUserId id;

    @Column(name = "project_role", length = 50)
    private String projectRole;
}
