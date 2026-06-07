CREATE DATABASE IF NOT EXISTS taskflow_db;
USE taskflow_db;

CREATE TABLE tasks (
  id INT NOT NULL AUTO_INCREMENT,
  title VARCHAR(255) NOT NULL,
  description TEXT,
  status VARCHAR(50) DEFAULT 'PENDING',
  PRIMARY KEY (id)
);

-- Sample data
INSERT INTO tasks (title, description, status) VALUES
('Setup project', 'Initialize Spring Boot project', 'DONE'),
('Create REST APIs', 'Implement CRUD endpoints', 'IN_PROGRESS'),
('Write unit tests', 'Test all service methods', 'PENDING');
