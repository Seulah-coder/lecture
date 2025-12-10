package io.code.lecture.infrastructure.lecture;

import org.springframework.data.jpa.repository.JpaRepository;

import io.code.lecture.domain.lecture.Lecture;

public interface LectureJpaRepository extends JpaRepository<Lecture, Long> {
    
}
