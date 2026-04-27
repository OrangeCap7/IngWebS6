package tpspring.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import tools.jackson.databind.ObjectMapper;
import tpspring.model.Todo;

import java.util.Map;
import java.util.Optional;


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

    @Autowired private ObjectMapper objectMapper;

    public Optional<Todo> modifyTodo(Map<String,Object> partialTodo, Long id) {
        Optional<Todo> todoOpt = repository.findById(id);
        if (todoOpt.isEmpty()){ // Correction ici : s'arrêter si VIDE
            return Optional.empty();
        }
        Todo existing = todoOpt.get();
        try {
            objectMapper.updateValue(existing, partialTodo);
            return Optional.of(repository.save(existing));
        } catch(Exception ex) {
            return Optional.empty();
        }
    }

    public Todo findTodo(final long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "id not found"));
    }



}
