package org.example.taskmanagerapi2.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;//
    @NonNull
    private String context;//
    @Enumerated(EnumType.STRING)
    private Status status;//
    private LocalDate createdate;//
    private LocalDate completedate;//null
    private LocalDate duedate;//
    @PrePersist
    public void oncre(){
        this.createdate=LocalDate.now();
        this.status = Status.PENDING;
    }
}
