package bruninho.Barbeiro.Controller.Admin.configuracao;
import bruninho.Barbeiro.service.HorariosService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/admin/configuracao")
public class ConfiguracaoController {

    private final HorariosService service;

    public ConfiguracaoController(HorariosService service){
        this.service=service;
    }

    public record AparenciaRequest(@jakarta.validation.constraints.NotNull bruninho.Barbeiro.domain.TemaSistema temaSistema) {}

    @PutMapping("/aparencia")
    public void aparencia(@Valid @RequestBody AparenciaRequest r){
        service.salvarTema(r.temaSistema());
    }

    @GetMapping
    public ConfiguracaoResponse consultar(){
        return service.consultar();
    }

    @PutMapping
    public ConfiguracaoResponse salvar(@Valid @RequestBody SalvarConfiguracaoRequest r){
        return service.salvar(r);
    }
}
