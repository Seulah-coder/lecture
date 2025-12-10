package io.code.lecture.domain.lecture;

import java.time.LocalDateTime;

import io.code.lecture.domain.user.User;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Registration {

    @Id @GeneratedValue
    private Long id;

    @ManyToOne
    private Lecture lecture;

    @ManyToOne
    private User user;

    private LocalDateTime registeredAt;
    
}
