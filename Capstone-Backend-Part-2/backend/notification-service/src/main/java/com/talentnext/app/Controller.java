package com.talentnext.app;
import java.util.*; import org.springframework.web.bind.annotation.*; import org.springframework.http.HttpStatus; import jakarta.validation.Valid;
 @RestController @RequestMapping("/api/notifications") public class Controller { final BusinessService service; public Controller(BusinessService service){this.service=service;}
 @GetMapping public List<Notification> all(){return service.all();}
 @GetMapping("/{id}") public Notification get(@PathVariable long id){return service.get(id);}

}
