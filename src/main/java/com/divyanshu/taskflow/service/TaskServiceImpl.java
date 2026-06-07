package com.divyanshu.taskflow.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.divyanshu.taskflow.dao.TaskDAO;
import com.divyanshu.taskflow.model.Task;

@Service
public class TaskServiceImpl implements TaskService {

	@Autowired
	private TaskDAO taskDAO;

	@Override
	@Transactional
	public void save(Task task) {
		taskDAO.save(task);
	}

	@Override
	@Transactional
	public List<Task> get() {
		return taskDAO.get();
	}

	@Override
	@Transactional
	public Task get(int id) {
		return taskDAO.get(id);
	}

	@Override
	@Transactional
	public void delete(int id) {
		taskDAO.delete(id);
	}
}
