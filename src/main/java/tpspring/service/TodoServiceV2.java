package tpspring.service;

import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import tpspring.model.Todo;

import java.util.HashMap;
import java.util.Map;


@Service
public class TodoServiceV2 {

    //private final Map<Long, Todo> todos = new HashMap<>();
    //private Long cpt=0L;
    @Autowired
    private TodoCrudRepository repository;

    public TodoServiceV2(TodoCrudRepository repository) {
        this.repository = repository;
    }

    public Todo addTodo(final Todo todo) {
        return repository.save(todo);
    }
    // true if newTodo corresponds to an existing todo
    public boolean replaceTodo(final Todo newTodo) {
        if(repository.findById(newTodo.getId()).isPresent()) {
            repository.save(newTodo);
            return true;
        }else{
            return false;
        }
    }
    // true if id corresponds to an existing todo
    public boolean removeTodo(final long id) {
        if(repository.findById(id).isPresent()) {
            repository.delete(repository.findById(id).get());
            return true;
        }else{
            return false;
        }
    }

    public Todo modifyTodo(final Todo partialTodo) {
        Todo existing = repository.findById(partialTodo.getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        if (partialTodo.getTitle() != null) existing.setTitle(partialTodo.getTitle());
        if (partialTodo.getOwner() != null) existing.setOwner(partialTodo.getOwner());
        if (partialTodo.getDescription() != null) existing.setDescription(partialTodo.getDescription());

        return repository.save(existing);
    }

    public Todo findTodo(final long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "id not found"));
    }



}
