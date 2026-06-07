package com.divyanshu.taskflow.service;

import java.util.List;
import com.divyanshu.taskflow.model.Task;

public interface TaskService {
	void save(Task task);
	List<Task> get();
	Task get(int id);
	void delete(int id);
}
