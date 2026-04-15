package com.example.To.Do.List.Service;

import com.example.To.Do.List.Models.Todo;
import com.example.To.Do.List.Repository.TodoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoService {
    @Autowired
    private TodoRepository todoRepository;
    public Todo saveTodo(Todo todo){
         return  todoRepository.save(todo);
    }
    public List<Todo>getAllTodo(){
        return todoRepository.findAll();
    }

    public Todo getTodoById(int id) {
        return todoRepository.findById(id).orElse(null);
    }
    public Todo updateTodo(int id,Todo todo){
        Todo existing=todoRepository.findById(id).orElse(null);
        if(existing!=null){
            existing.setTitle(todo.getTitle());
            existing.setIscompleted(todo.isIscompleted());
            return todoRepository.save(existing);
        }
        return null;
    }
    
    public void deleteTodo(int id){
        todoRepository.deleteById(id);
    }

}
