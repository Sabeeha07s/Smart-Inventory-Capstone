package com.talentnext.app;
import java.util.*; import org.springframework.web.bind.annotation.*; import org.springframework.http.HttpStatus; import jakarta.validation.Valid;
 @RestController @RequestMapping("/api/purchase-orders") public class Controller { final BusinessService service; public Controller(BusinessService service){this.service=service;}
 @GetMapping public List<PurchaseOrder> all(){return service.all();}
 @GetMapping("/{id}") public PurchaseOrder get(@PathVariable long id){return service.get(id);}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public PurchaseOrder create(@Valid @RequestBody PurchaseOrder value){return service.create(value);}
 @PutMapping("/{id}") public PurchaseOrder update(@PathVariable long id,@Valid @RequestBody PurchaseOrder value){return service.update(id,value);}
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable long id){service.delete(id);}

 }