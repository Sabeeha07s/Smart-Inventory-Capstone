package com.talentnext.app;
import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.web.server.ResponseStatusException;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.util.Optional;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;
class AuthControllerTest {
 final String secret="test-only-32-byte-secret-do-not-deploy";
 @Test void validLoginProducesSignedToken(){
  AccountRepository repo=mock(AccountRepository.class);
  Account a=new Account();a.username="admin";a.role="ADMIN";a.passwordHash=new BCryptPasswordEncoder().encode("test-password");
  when(repo.findByUsername("admin")).thenReturn(Optional.of(a));
  AuthController controller=new AuthController(repo,secret);
  String token=(String)controller.login(new AuthController.Credentials("admin","test-password")).get("token");
  var decoder=NimbusJwtDecoder.withSecretKey(new SecretKeySpec(secret.getBytes(StandardCharsets.UTF_8),"HmacSHA256")).build();
  assertEquals("admin",decoder.decode(token).getSubject());
 }
 @Test void invalidLoginIsRejected(){
  AccountRepository repo=mock(AccountRepository.class);
  when(repo.findByUsername("unknown")).thenReturn(Optional.empty());
  AuthController controller=new AuthController(repo,secret);
  assertThrows(ResponseStatusException.class,()->controller.login(new AuthController.Credentials("unknown","wrong")));
 }
}
