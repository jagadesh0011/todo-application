package miniproject.demo;

import miniproject.demo.models.todoapp;
import org.apache.juli.logging.Log;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class todoservice {

    @Autowired
    private  todores todoRepository; // Spring injects this


    // Non-static method!
    public todoapp createTodo(todoapp todo) {
        return todoRepository.save(todo);
    }
    public todoapp gettodobyid(Long id){
        return todoRepository.findById(id).orElseThrow(() ->new RuntimeException("todo not found"));
    }

    public  List<todoapp> getTodos(){
        return todoRepository.findAll();
    }

    public todoapp updatetodo (todoapp todo){
        return todoRepository.save(todo);
    }

    public void deleteid (todoapp todo){
        todoRepository.delete(todo);
    }
    public void deleteid(Long id){
         todoRepository.delete(gettodobyid(id));
    }

}

