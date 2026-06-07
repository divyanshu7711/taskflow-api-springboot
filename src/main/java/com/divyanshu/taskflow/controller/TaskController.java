package com.divyanshu.taskflow.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.divyanshu.taskflow.model.Task;
import com.divyanshu.taskflow.service.TaskService;

@RestController
@RequestMapping("/api")
public class TaskController {

	@Autowired
	private TaskService taskService;

	// CREATE
	@PostMapping("/tasks")
	public Task save(@RequestBody Task taskObj) {
		taskService.save(taskObj);
		return taskObj;
	}

	// READ ALL
	@GetMapping("/tasks")
	public List<Task> get() {
		return taskService.get();
	}

	// READ ONE
	@GetMapping("/tasks/{id}")
	public Task get(@PathVariable int id) {
		Task taskObj = taskService.get(id);
		if (taskObj == null) {
			throw new RuntimeException("Task not found for id: " + id);
		}
		return taskObj;
	}

	// UPDATE
	@PutMapping("/tasks")
	public Task update(@RequestBody Task taskObj) {
		taskService.save(taskObj);
		return taskObj;
	}

	// DELETE
	@DeleteMapping("/tasks/{id}")
	public String delete(@PathVariable int id) {
		taskService.delete(id);
		return "Task deleted successfully with id: " + id;
	}
}
