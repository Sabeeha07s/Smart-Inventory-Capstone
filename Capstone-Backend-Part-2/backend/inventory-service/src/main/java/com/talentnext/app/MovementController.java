package com.talentnext.app;
import org.springframework.web.bind.annotation.*; import jakarta.validation.Valid; import jakarta.validation.constraints.*; import java.util.*; import java.security.Principal; import org.springframework.cloud.client.circuitbreaker.CircuitBreakerFactory; import org.springframework.context.annotation.*; import org.apache.kafka.clients.admin.NewTopic; import org.springframework.kafka.config.TopicBuilder;
@RestController @RequestMapping("/api/inventory") public class MovementController {
 final StockOperations operations; final Repository repo; final MovementRepository movements; final CatalogClient catalog; final CircuitBreakerFactory<?,?> circuit;
 public MovementController(StockOperations o,Repository r,MovementRepository m,CatalogClient c,CircuitBreakerFactory<?,?> b){operations=o;repo=r;movements=m;catalog=c;circuit=b;}
 public record Move(@NotBlank String direction,@Positive int quantity){}
 @PostMapping("/{id}/movements") public Movement move(@PathVariable long id,@Valid @RequestBody Move m,Principal p){return operations.move(id,m.direction(),m.quantity(),p.getName());}
 @GetMapping("/movements") public List<Movement> history(){return movements.findAll();}
 @GetMapping("/low-stock") public List<Stock> low(){return repo.findAll().stream().filter(s->s.quantity<=s.minimumStock).toList();}
 @GetMapping("/report") public Map<String,Object> report(){List<Stock> stocks=repo.findAll();return Map.of("stockRecords",stocks.size(),"units",stocks.stream().mapToLong(s->s.quantity).sum(),"lowStock",stocks.stream().filter(s->s.quantity<=s.minimumStock).count());}
 @GetMapping("/catalog/{id}") public Map<String,Object> product(@PathVariable long id,@RequestHeader("Authorization") String token){return circuit.create("catalog").run(()->Map.of("available",true,"product",catalog.product(id,token)),ex->Map.of("available",false,"message","Product service unavailable"));}
 @Bean NewTopic inventoryAlerts(){return TopicBuilder.name("inventory-alerts").partitions(1).replicas(1).build();}
}