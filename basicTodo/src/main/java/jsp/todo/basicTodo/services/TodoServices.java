package jsp.todo.basicTodo.services;

import java.util.List;
import java.util.Optional;
import java.util.function.Function;

import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.FluentQuery.FetchableFluentQuery;
import org.springframework.stereotype.Service;

import jsp.todo.basicTodo.models.Task;
import jsp.todo.basicTodo.repository.TaskRepository;

@Service
public class TodoServices {
    
	
	private final TaskRepository taskRepository;
		

	public TodoServices(TaskRepository taskRepository) {
		super();
		this.taskRepository = taskRepository;
	}


	public List<Task> getAllTasks() {
		// TODO Auto-generated method stub
		return taskRepository.findAll() ;
	}
	
	//postman----------------
	public Task saveTask(Task task) {
        return taskRepository.save(task);
    }
	
	public void deleteTask(Long id) {
	    taskRepository.deleteById(id);
	}

// ui-------------------------
	public void createTask(String title) {
		// TODO Auto-generated method stub
		Task task = new Task();
		task.setTitle(title);
		task.setCompleted(false);
		taskRepository.save(task);
		
	}


	public void deleteTasks(Long id) {
		// TODO Auto-generated method stub
		taskRepository.deleteById(id);
		
	}


	public void toggleTasks(Long id) {
		// TODO Auto-generated method stub
		Task task = taskRepository.findById(id)
				.orElseThrow(()-> new IllegalArgumentException("Invalid task id"));
				task.setCompleted(!task.isCompleted());
		taskRepository.save(task);
	}



}
