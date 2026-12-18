package org.example.controllerrestcrud.Controller;

import org.example.controllerrestcrud.Model.Task;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/task")
public class TaskController {

    ArrayList<Task> tasks = new ArrayList<>();

    @GetMapping("/get")
    public ArrayList<Task> getTasks() {
        return tasks;
    }

    @PostMapping("/add")
    public String addTask(@RequestBody Task task) {
        tasks.add(task);
        return "task added";
    }

    @PutMapping("/update/{id}")
    public String updateTask(@PathVariable int id, @RequestBody Task task) {
        for (int i = 0; i < tasks.size(); i++) {
            if (tasks.get(i).getId() == id) {
                tasks.set(i, task);
                return "task updated";
            }
        }
        return "task not found";
    }

    @DeleteMapping("/delete/{id}")
    public String deleteTask(@PathVariable int id) {
        for (int i = 0; i < tasks.size(); i++) {
            if (tasks.get(i).getId() == id) {
                tasks.remove(i);
                return "task deleted";
            }
        }
        return "task not found";
    }

    @PutMapping("/change-status/{id}")
    public String changeStatus(@PathVariable int id) {
        for (Task task : tasks) {
            if (task.getId() == id) {
                task.setStatus(!task.isStatus());
                if (task.isStatus()) {
                    return "task is done";
                }
                return "task is not done";
            }
        }
        return "task not found";
    }

    @GetMapping("/search/{title}")
    public ArrayList<Task> searchByTitle(@PathVariable String title) {
        ArrayList<Task> result = new ArrayList<>();
        for (Task task : tasks) {
            if (task.getTitle().equalsIgnoreCase(title)) {
                result.add(task);
            }
        }
        return result;
    }
}