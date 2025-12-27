package org.example.todoapispring;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.ArrayList;

@RestController
public class TodoController {
    private static List<Todo> todoList;
    TodoController(){
        todoList = new ArrayList<>();
        todoList.add(new Todo(1,false, "Read a Book", 1));
        todoList.add(new Todo(2,false, "Write a Book", 2));
    }

    @GetMapping("/todos")
    public List<Todo> getTodos(){
        return todoList;
    }

    @PostMapping("/todos")
    public Todo createTodo(@RequestBody Todo newTodo){
        todoList.add(newTodo);
        return newTodo;
    }
}
