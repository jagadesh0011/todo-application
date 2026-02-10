package miniproject.demo;


import miniproject.demo.models.todoapp;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;


@Component

public interface todores extends JpaRepository<todoapp, Long> {

}
