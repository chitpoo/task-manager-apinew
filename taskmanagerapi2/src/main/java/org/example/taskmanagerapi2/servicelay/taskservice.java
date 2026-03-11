package org.example.taskmanagerapi2.servicelay;

import lombok.RequiredArgsConstructor;
import org.example.taskmanagerapi2.javarepo;
import org.example.taskmanagerapi2.model.ReadingTaskDto;
import org.example.taskmanagerapi2.model.createtaskDTO;
import org.example.taskmanagerapi2.model.task;
import org.jspecify.annotations.NonNull;
import org.springframework.scheduling.config.Task;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class taskservice {
    private final javarepo jrepo;

    public void createtask(createtaskDTO cdto) {
        task t = new task();
        t.setContext(cdto.context());
        t.setDuedate(cdto.duedate());
        jrepo.save(t);
    }
    public List<ReadingTaskDto> getalltask(){
        return jrepo.findAll().stream()
                .map(this::retreaddto)
                .toList();

    }
    public ReadingTaskDto getatasksbyid(Long id) {
        return jrepo.findById(id).
                map(this::retreaddto)
                .orElseThrow(() -> new RuntimeException("Task not found with id: " + id));
    }
    public ReadingTaskDto retreaddto(@NonNull task tasken){
        return new ReadingTaskDto(
                tasken.getId(),
                tasken.getContext(),
                tasken.getStatus(),
                tasken.getCreatedate(),
                tasken.getCompletedate(),
                tasken.getDuedate()
        );
    }

}
