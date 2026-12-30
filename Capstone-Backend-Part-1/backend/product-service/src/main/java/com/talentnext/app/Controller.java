package com.talentnext.app;
import java.util.*; import org.springframework.web.bind.annotation.*; import org.springframework.http.HttpStatus; import jakarta.validation.Valid;
 @RestController @RequestMapping("/api/products") public class Controller { final BusinessService service; public Controller(BusinessService service){this.service=service;}
 @GetMapping public List<Product> all(){return service.all();}
 @GetMapping("/{id}") public Product get(@PathVariable long id){return service.get(id);}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Product create(@Valid @RequestBody Product value){return service.create(value);}
 @PutMapping("/{id}") public Product update(@PathVariable long id,@Valid @RequestBody Product value){return service.update(id,value);}
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable long id){service.delete(id);}

 }