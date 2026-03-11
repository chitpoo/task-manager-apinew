package org.example.taskmanagerapi2.controllerlay;

import lombok.RequiredArgsConstructor;
import org.example.taskmanagerapi2.model.ReadingTaskDto;
import org.example.taskmanagerapi2.model.createtaskDTO;
import org.example.taskmanagerapi2.model.task;
import org.example.taskmanagerapi2.servicelay.taskservice;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
public class taskcontroller {
    private final taskservice ts;
    @PutMapping("/create")
    public void createnewtask(@RequestBody createtaskDTO cdto){
        ts.createtask(cdto);
    }
    @GetMapping("/get/tasks")
    public List<ReadingTaskDto> getalltasks(){
        return ts.getalltask();
    }
    @GetMapping("/get/tasks/{id}")
    public ReadingTaskDto FindById(@PathVariable Long id){
        return ts.getatasksbyid(id);
    }
}
