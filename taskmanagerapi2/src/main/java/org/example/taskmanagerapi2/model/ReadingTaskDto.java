package org.example.taskmanagerapi2.model;

import java.time.LocalDate;

public record ReadingTaskDto(Long id,String context,Status status,LocalDate createdate, LocalDate completedate,LocalDate duedate) {

}
