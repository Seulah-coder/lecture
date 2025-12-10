package io.code.lecture.domain.lecture;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Lecture {

    @Id @GeneratedValue
    private Long id;

    private String name;

    private String speaker;

    private LocalDate date;

    private int capacity = 30;

    @OneToMany(mappedBy = "lecture")
    private List<Registration> registrations;

    public boolean isFull() {
        return registrations.size() >= capacity;
    }
    
}
