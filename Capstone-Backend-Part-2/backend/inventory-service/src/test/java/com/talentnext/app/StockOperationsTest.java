package com.talentnext.app;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.server.ResponseStatusException;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
@ExtendWith(MockitoExtension.class)
class StockOperationsTest {
 @Mock Repository repo; @Mock MovementRepository movements; @Mock KafkaTemplate<String,String> events;
 @InjectMocks StockOperations operations;
 @Test void outwardCannotExceedBalance(){
  Stock stock=new Stock();stock.quantity=2;when(repo.lock(1L)).thenReturn(Optional.of(stock));
  assertThrows(ResponseStatusException.class,()->operations.move(1L,"OUT",3,"employee"));
  assertEquals(2,stock.quantity);verifyNoInteractions(movements,events);
 }
 @Test void inwardUpdatesBalance(){
  Stock stock=new Stock();stock.quantity=5;when(repo.lock(1L)).thenReturn(Optional.of(stock));
  Movement result=operations.move(1L,"IN",3,"employee");
  assertEquals(8,stock.quantity);assertEquals(8,result.balance);verify(movements).save(result);
 }
}
