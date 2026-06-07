package com.divyanshu.taskflow.dao;

import java.util.List;
import javax.persistence.EntityManager;
import org.hibernate.Session;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import com.divyanshu.taskflow.model.Task;

@Repository
public class TaskDAOImpl implements TaskDAO {

	@Autowired
	private EntityManager entityManager;

	@Override
	public void save(Task task) {
		Session session = entityManager.unwrap(Session.class);
		session.saveOrUpdate(task);
	}

	@Override
	public List<Task> get() {
		Session session = entityManager.unwrap(Session.class);
		Query<Task> query = session.createQuery("from Task", Task.class);
		return query.getResultList();
	}

	@Override
	public Task get(int id) {
		Session session = entityManager.unwrap(Session.class);
		return session.get(Task.class, id);
	}

	@Override
	public void delete(int id) {
		Session session = entityManager.unwrap(Session.class);
		Task task = session.get(Task.class, id);
		if (task != null) {
			session.delete(task);
		}
	}
}
