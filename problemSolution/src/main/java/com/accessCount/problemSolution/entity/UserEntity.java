package com.accessCount.problemSolution.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalTime;

@Entity
@Table(name = "user_entity")
@Getter
@Setter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String userName;
    private Integer accessCount;
    private LocalTime startSession;
    private LocalTime endSession;
    @Column(name = "curr_time")
    private LocalTime currTime;


}
