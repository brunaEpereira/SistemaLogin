package sistemaLogin.Controller;

import sistemaLogin.Entity.Usuario;
import sistemaLogin.Service.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuario")
@RequiredArgsConstructor
@CrossOrigin("*")
public class UsuarioController {

    private final UsuarioService service = new UsuarioService();

    @PostMapping("/cadastrar")
    public String cadastrar(
            @RequestBody Usuario usuario){

        return service.cadastrar(usuario);
    }

    @PostMapping("/login")
    public String login(
            @RequestBody Usuario usuario){

        return service.login(usuario);
    }

    @GetMapping("/logado")
    public Usuario logado(){

        return service.logado();
    }
}