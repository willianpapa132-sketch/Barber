package bruninho.Barbeiro.Controller.auth;
import bruninho.Barbeiro.domain.TemaSistema;
import bruninho.Barbeiro.repository.ConfiguracaoBarbeariaRepository;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/auth/aparencia")
public class AparenciaController {
 private final ConfiguracaoBarbeariaRepository repository;
 public AparenciaController(ConfiguracaoBarbeariaRepository repository){this.repository=repository;}
 public record Aparencia(TemaSistema temaSistema) {}
 @GetMapping public Aparencia consultar(){return new Aparencia(repository.atual().map(c -> c.getTemaSistema()).orElse(TemaSistema.LIGHT));}
}
