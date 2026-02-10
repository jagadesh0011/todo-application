package miniproject.demo;

import miniproject.demo.models.todoapp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/todo")

public class todo {
    @Autowired
    private todoservice TodoService;
    
    @GetMapping("/{id}")
    ResponseEntity<todoapp> gettodobyid(@PathVariable long id){
        try{
            todoapp createdtodo = TodoService.gettodobyid(id);

            return new ResponseEntity<>(TodoService.gettodobyid(id), HttpStatus.CREATED);
        }
        catch(RuntimeException exception){
            return new ResponseEntity<>(null,HttpStatus.NOT_FOUND);
        }
     }
     
     @GetMapping
     ResponseEntity<List<todoapp>> getTodos(){
         return new ResponseEntity<List<todoapp>>(TodoService
                 .getTodos(), HttpStatus.OK);
     }

    
    @PostMapping("/create")
    public ResponseEntity<todoapp> createTodo(@RequestBody todoapp todo) {
            todoapp createdtodo = TodoService.createTodo(todo);
            return new ResponseEntity<>(TodoService.createTodo(todo), HttpStatus.OK);
    }


    @PutMapping
        ResponseEntity<todoapp>updatetodo(@RequestBody todoapp todo) {
        return new ResponseEntity<>(TodoService.updatetodo(todo), HttpStatus.OK);
    }

    @DeleteMapping ("/{id}")
    void deleteid (@PathVariable Long id){
        TodoService.deleteid(id);
    }

}

