package tpspring.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import tpspring.controller.dto.NamedDTO;
import tpspring.model.Todo;
import tpspring.service.TodoServiceV2;

import java.util.Map;
import java.util.Optional;


@RestController
@RequestMapping("api/v2/public/todo")
@CrossOrigin
public class TodoControllerV2 {

    @Autowired
    private final TodoServiceV2 todos;

    public TodoControllerV2(final TodoServiceV2 todos){
        super();
        this.todos=todos;
    }

    @GetMapping(path = "todo/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public Todo getid(@PathVariable Long id) {
        return todos.findTodo(id);
    }

    @PostMapping(path = "todo", consumes = MediaType.APPLICATION_JSON_VALUE)
    public Todo postTodo(@RequestBody Todo t) {
        return todos.addTodo(t);
    }

    @DeleteMapping(path = "todo/{id}")
    public void deleteid(@PathVariable Long id) {
        if (!todos.removeTodo(id)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "id not found");
        };
    }

    @PutMapping(path = "todo", consumes = MediaType.APPLICATION_JSON_VALUE)
    public Todo putTodo(@RequestBody Todo t) {
        if(todos.replaceTodo(t)){
            return t;
        }else{
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "id not found");
        }
    }

    @PatchMapping(path = "todo/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    public Optional<Todo> patchTodo(@RequestBody Map<String,Object> partialTodo, @PathVariable Long id) {
        return todos.modifyTodo(partialTodo,id);
    }


}
