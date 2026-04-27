package tpspring.service;

import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import tpspring.model.Todo;

import java.util.HashMap;
import java.util.Map;

@Getter
@Setter
@Service
public class TodoServiceV1 {

    private final Map<Long, Todo> todos = new HashMap<>();
    private Long cpt=0L;

    public TodoServiceV1() {
        super();
        //this.todos.put(cpt, new Todo(0, "title1", "owner1", "description1"));
        cpt++;
        //this.todos.put(cpt, new Todo(1, "title2", "owner2", "description2"));
        cpt++;
    }

    public Todo addTodo(final Todo todo) {
        if(todos.get(cpt) == null) {
            todos.put(cpt, todo);
            todo.setId(cpt++);
            return todo;
        }
        return null;
    }
    // true if newTodo corresponds to an existing todo
    public boolean replaceTodo(final Todo newTodo) {
        if(todos.get(newTodo.getId())==null) {
            return false;
        }else{
            todos.put(newTodo.getId(), newTodo);
            return true;
        }
    }
    // true if id corresponds to an existing todo
    public boolean removeTodo(final long id) {
        if(todos.get(id)==null) {
            return false;
        }else{
            todos.remove(id);
            return true;
        }
    }

    public Todo modifyTodo(final Todo partialTodo) {

        if(todos.get(partialTodo.getId())==null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "id not found");
        }else{
            Todo existing = todos.get(partialTodo.getId());
            if (partialTodo.getTitle() != null) existing.setTitle(partialTodo.getTitle());
            if (partialTodo.getOwner() != null) existing.setOwner(partialTodo.getOwner());
            if (partialTodo.getDescription() != null) existing.setDescription(partialTodo.getDescription());
            return todos.get(partialTodo.getId());
        }
    }

    public Todo findTodo(final long id) {
        if(todos.get(id)==null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "id not found");
        }else{
            return todos.get(id);
        }
    }


}
