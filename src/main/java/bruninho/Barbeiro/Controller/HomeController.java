package bruninho.Barbeiro.Controller;

import org.springframework.security.core.Authentication;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    private final bruninho.Barbeiro.repository.ConfiguracaoBarbeariaRepository configuracoes;
    public HomeController(bruninho.Barbeiro.repository.ConfiguracaoBarbeariaRepository configuracoes){this.configuracoes=configuracoes;}
    @org.springframework.web.bind.annotation.ModelAttribute("temaSistema")
    public String temaSistema(){
        if(bruninho.Barbeiro.platform.TenantContext.isPlatform()) return "LIGHT";
        return configuracoes.atual().map(c -> c.getTemaSistema().name()).orElse("LIGHT");
    }


    @GetMapping("/")
    public String home(Authentication authentication) {
        if (authentication.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"))) {
            return "redirect:/admin/home";
        }
        boolean barbeiro = authentication.getAuthorities().stream()
                .anyMatch(authority -> authority.getAuthority().equals("ROLE_BARBEIRO"));

        if (barbeiro) {
            return "redirect:/barbeiro/home";
        }
        return "forward:/client/index.html";
    }

    @GetMapping("/home")
    public String homeCompatibilidade() {
        return "redirect:/";
    }

    @GetMapping({"/admin", "/admin/home", "/admin/caixa", "/admin/cadastros", "/admin/cadastros/barbeiros", "/admin/cadastros/servicos", "/admin/cadastros/produtos", "/admin/cadastros/planos-mensais"})
    public String admin() {
        return "forward:/client/index.html";
    }

    @GetMapping("/favicon.ico")
    public ResponseEntity<Void> favicon() {
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/login")
    public String login(Authentication authentication) {
        if (usuarioAutenticado(authentication)) {
            return "redirect:/";
        }
        return "login";
    }

    @org.springframework.web.bind.annotation.ModelAttribute("platformLogin")
    public boolean platformLogin(){
        return bruninho.Barbeiro.platform.TenantContext.isPlatform();
    }

    private boolean usuarioAutenticado(Authentication authentication) {
        return authentication != null
                && authentication.isAuthenticated()
                && !(authentication instanceof AnonymousAuthenticationToken);
    }
}
