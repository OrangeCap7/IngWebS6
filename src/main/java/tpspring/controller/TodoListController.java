package tpspring.controller;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import tpspring.controller.dto.NamedDTO;
import tpspring.controller.dto.TodoAndTodolistIdDTO;
import tpspring.model.Todo;
import tpspring.model.TodoList;
import tpspring.service.TodoListService;


@RestController
@RequestMapping("api/v2/public/todolist")
@CrossOrigin
public class TodoListController {

    private final TodoListService todos;

    public TodoListController(final TodoListService todos){
        super();
        this.todos=todos;
    }

    @PostMapping(path = "todo", consumes = MediaType.APPLICATION_JSON_VALUE)
    public TodoList postTodo(@RequestBody NamedDTO dto) {
        return todos.addTodoList(new TodoList(dto.name()));
    }

    @PostMapping(path = "todoadd", consumes = MediaType.APPLICATION_JSON_VALUE)
    public Todo postTodo(@RequestBody TodoAndTodolistIdDTO ObjetQuiAlesDeux) {
        return todos.addTodoInTodoList(ObjetQuiAlesDeux.todoListId(), ObjetQuiAlesDeux.todoId());
    }




}
