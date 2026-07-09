package com.spring.helloworld;
import com.spring.helloworld.models.ToDo;
import java.util.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/todo")
public class ToDoController {
    private final ToDoService toDoService;

    public ToDoController(ToDoService toDoService) {
        this.toDoService = toDoService;
    }

    @GetMapping("/{id}")
    ResponseEntity<ToDo> getToDoById(@PathVariable Long id){
        try{
            ToDo createdTodo = toDoService.getToDoById(id);
            return new ResponseEntity<>(createdTodo, HttpStatus.OK);
        }catch(RuntimeException exception){
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        }

    }
    @GetMapping
    ResponseEntity<List<ToDo>> getTodos(){
        return new ResponseEntity<List<ToDo>>(toDoService.getTodos(), HttpStatus.OK);
    }
    @PostMapping("/create")
    ResponseEntity<ToDo> createUser(@RequestBody ToDo todo){
        return new ResponseEntity<>(toDoService.createToDo(todo), HttpStatus.CREATED);
    }
    @PutMapping
    ResponseEntity<ToDo> updateTodoById(@RequestBody ToDo todo){
        return new ResponseEntity<>(toDoService.updateTodo(todo), HttpStatus.OK);
    }
    @DeleteMapping("/{id}")
    void deleteTodoById(@PathVariable long id){
        toDoService.deleteTodoById(id);
    }
}
