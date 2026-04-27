package tpspring.service;



import org.springframework.stereotype.Service;
import tpspring.model.Todo;
import tpspring.model.TodoList;


@Service
public class TodoListService {

    private TodoCrudRepository repositoryTodo;

    private TodoListCrudRepository repositoryTodoList;

    public TodoListService(TodoListCrudRepository repositoryTodoList, TodoCrudRepository repositoryTodo) {
        this.repositoryTodoList = repositoryTodoList;
        this.repositoryTodo = repositoryTodo;
    }

    public TodoList addTodoList(final TodoList todoList) {
        return repositoryTodoList.save(todoList);
    }

    public Todo addTodoInTodoList(Long todoListId, Long todoId) {

        TodoList tod=repositoryTodoList.findById(todoListId).orElseThrow(()->new RuntimeException("todoList not found"));
        Todo to=repositoryTodo.findById(todoId).orElseThrow(()-> new RuntimeException("todo not found"));
        tod.getTodos().add(to);
        return to;
    }

}
