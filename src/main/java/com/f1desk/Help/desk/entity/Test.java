package com.f1desk.Help.desk.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="test")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Test {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "test_id")
    private Long testId;

    @Column(name = "test_name", nullable = false)
    private String testName;
}
