package org.example.todoapispring;

import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.ArrayList;

@RestController
public class TodoController {
    private static List<Todo> todos;
    TodoController(){
        todos = new ArrayList<>();
        todos.add(new Todo(1,false, "Read a Book", 1));
        todos.add(new Todo(2,false, "Write a Book", 2));
    }
}
