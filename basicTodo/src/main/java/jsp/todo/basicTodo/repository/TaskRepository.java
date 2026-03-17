package jsp.todo.basicTodo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import jsp.todo.basicTodo.models.Task;

public interface TaskRepository extends JpaRepository<Task, Long> {

}
