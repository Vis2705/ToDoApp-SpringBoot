package com.spring.helloworld;
import java.util.*;
import com.spring.helloworld.models.ToDo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ToDoService {
    @Autowired
    private ToDoRepository todoRepository;

    public ToDo createToDo(ToDo todo){
        return todoRepository.save(todo);
    }
    public ToDo getToDoById(Long id){
        return todoRepository.findById(id).orElseThrow(() -> new RuntimeException("TOD0 not found"));
    }
    public List<ToDo> getTodos(){
        return todoRepository.findAll();
    }

    public ToDo updateTodo(ToDo todo){
        return todoRepository.save(todo);
    }
    public void deleteTodoById(Long id){
        todoRepository.delete(getToDoById(id));
    }
    public void deleteTodo(ToDo todo){
        todoRepository.delete(todo);
    }
}
