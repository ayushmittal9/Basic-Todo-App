package jsp.todo.basicTodo.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import jsp.todo.basicTodo.models.Task;
import jsp.todo.basicTodo.services.TodoServices;

@Controller
public class TaskController {
   private final TodoServices todoService;
   
   public TaskController(TodoServices todoService) {
	super();
	this.todoService = todoService;
}

   @GetMapping("/")
   public String getTasks(Model model) {
	   List<Task> tasks =  todoService.getAllTasks();
	   model.addAttribute("tasks", tasks);
	   return "tasks";
   }
   
   //postman---------------------
   
   @PostMapping("/tasks")
   @ResponseBody
   public Task addTask(@RequestBody Task task) {
       return todoService.saveTask(task);
   }
   
   @DeleteMapping("/tasks/{id}")
   @ResponseBody
   public String deleteTask(@PathVariable Long id) {
       todoService.deleteTask(id);
       return "Task deleted successfully";
   }
   
   // for ui----------------------------
   
   @PostMapping("/")
   public String createTasks(@RequestParam String title) {
	  todoService.createTask(title);
	   return "redirect:/";
   }
   
   @GetMapping("/{id}/delete")
   public String deleteTasks(@PathVariable Long id) {
	   todoService.deleteTasks(id);
	   return "redirect:/";
   }
   
   @GetMapping("/{id}/toggle")
   public String toggleTasks(@PathVariable Long id) {
	   todoService.toggleTasks(id);
	   return "redirect:/";
   }
}
