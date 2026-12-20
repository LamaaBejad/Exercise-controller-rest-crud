package org.example.controllerrestcrud.Controller;

import org.example.controllerrestcrud.ApiResponse.APIResponse2;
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
    public APIResponse2 addTask(@RequestBody Task task) {
        tasks.add(task);
        return new APIResponse2("task added");
    }

    @PutMapping("/update/{id}")
    public APIResponse2 updateTask(@PathVariable int id, @RequestBody Task task) {
        for (int i = 0; i < tasks.size(); i++) {
            if (tasks.get(i).getId() == id) {
                tasks.set(i, task);
                return new APIResponse2("task updated");
            }
        }
        return new APIResponse2("task not found");
    }

    @DeleteMapping("/delete/{id}")
    public APIResponse2 deleteTask(@PathVariable int id) {
        for (int i = 0; i < tasks.size(); i++) {
            if (tasks.get(i).getId() == id) {
                tasks.remove(i);
                return new APIResponse2("task deleted");
            }
        }
        return new APIResponse2("task not found");
    }

    @PutMapping("/change-status/{id}")
    public APIResponse2 changeStatus(@PathVariable int id) {
        for (Task task : tasks) {
            if (task.getId() == id) {
                task.setStatus(!task.isStatus());
                if (task.isStatus()) {
                    return new APIResponse2("task is done");
                }
                return new APIResponse2("task is not done");
            }
        }
        return new APIResponse2("task not found");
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