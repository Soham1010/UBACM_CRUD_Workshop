package com.example.ACM_CRUD_demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.objenesis.strategy.StdInstantiatorStrategy;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.ACM_CRUD_demo.Model.TaskModel;

import java.util.List;

@CrossOrigin(origins = "http://localhost:3000")
// Rest API
@RestController
public class Controller {

    @Autowired
    PostRepository repo;

    // Get mapping
    @GetMapping("/allTasks")
    public List<TaskModel> getAllTasks() {
        return repo.findAll();
    }


    @PostMapping("/addTask")
    public TaskModel addPost(@RequestBody TaskModel toAdd) {
        return repo.save(toAdd);
    }

    @PutMapping("/updateTask/{id}")
    public TaskModel updateTask(@PathVariable String id, @RequestBody TaskModel updatedTask) {
        TaskModel toUpdate = repo.findById(id).orElse(null);
        if (toUpdate != null) {
            toUpdate.matchTo(updatedTask);
            return repo.save(toUpdate);
        }
        return null;
    }

    @DeleteMapping("/deleteTask/{id}")
    public void deleteTask(@PathVariable String id) {
        repo.deleteById(id);
    }

}

