package tpspring.controller;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import tpspring.model.Todo;


@RestController
@RequestMapping("api/v1/public/todo")
@CrossOrigin
public class TodoControllerV1 {
    private final Map<Long, Todo> todos = new HashMap<>();
    private Long cpt=2L;

    public TodoControllerV1() {
        //this.todos.put(1L, new Todo(1, "title1", "owner1", "description1"));
        //this.todos.put(2L, new Todo(2, "title2", "owner2", "description2"));
    }

    @GetMapping(path = "todo/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public Todo getid(@PathVariable Long id) {
        if(todos.get(id)==null){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "id not found");
        }else{
            return todos.get(id);
        }
    }

    @PostMapping(path = "todo", consumes = MediaType.APPLICATION_JSON_VALUE)
    public Todo postTodo(@RequestBody Todo t) {
        todos.put(++cpt,t);
        return todos.get(cpt);
    }

    @DeleteMapping(path = "todo/{id}")
    public void deleteid(@PathVariable Long id) {
        if (todos.remove(id)==null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "id not found");
        };
    }

    @PutMapping(path = "todo", consumes = MediaType.APPLICATION_JSON_VALUE)
    public Todo putTodo(@RequestBody Todo t) {
        if(todos.get(t.getId())==null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "id not found");
        }else{
            todos.put(t.getId(),t);
            return todos.get(t.getId());
        }
    }

    @PatchMapping(path = "todo", consumes = MediaType.APPLICATION_JSON_VALUE)
    public Todo patchTodo(@RequestBody Todo t) {
        if(todos.get(t.getId())==null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "id not found");
        }else{
            Todo existing = todos.get(t.getId());
            if (t.getTitle() != null) existing.setTitle(t.getTitle());
            if (t.getOwner() != null) existing.setOwner(t.getOwner());
            if (t.getDescription() != null) existing.setDescription(t.getDescription());
            return todos.get(t.getId());
        }
    }
}
