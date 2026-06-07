package com.divyanshu.taskflow.dao;

import java.util.List;
import com.divyanshu.taskflow.model.Task;

public interface TaskDAO {
	void save(Task task);
	List<Task> get();
	Task get(int id);
	void delete(int id);
}
