package org.example.taskmanagerapi2;

import org.example.taskmanagerapi2.model.task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface javarepo extends JpaRepository<task,Long> {

}
