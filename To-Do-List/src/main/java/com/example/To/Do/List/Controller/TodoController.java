package com.example.To.Do.List.Controller;

import com.example.To.Do.List.Models.Todo;
import com.example.To.Do.List.Service.TodoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/todos")
public class TodoController {
    @Autowired
    private TodoService todoService;

@PostMapping
    public Todo createTodo( @RequestBody  Todo todo){
        return todoService.saveTodo(todo);//post mapping
    }
    @GetMapping
    public List<Todo>gettodo(){
    return todoService.getAllTodo();//get all the data
    }

    @GetMapping("/{id}")
    public Todo gettodobyid(@PathVariable int id){
    return todoService.getTodoById(id);
    }

    @DeleteMapping("/{id}")
    public String deletetodo(@PathVariable int id){
     todoService.deleteTodo(id);//delete
     return "Deleted successfully";
    }

    @PutMapping("/{id}")
    public Todo updatetodo(@PathVariable int id,@RequestBody Todo todo){
    return todoService.updateTodo(id,todo);
    }

}
