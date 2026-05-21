package sistemaLogin.Service;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import sistemaLogin.Entity.Usuario;
import sistemaLogin.Repository.UsuarioRepository;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository = null;

    private Usuario usuarioLogado;

    // CADASTRAR
    public String cadastrar(Usuario usuario){

        Usuario usuarioExistente =
                usuarioRepository.findByEmail(usuario.getEmail());

        if(usuarioExistente != null){
            return "Email já cadastrado";
        }

        usuarioRepository.save(usuario);

        return "Usuário cadastrado";
    }

    // LOGIN
    public String login(Usuario usuario){

        Usuario usuarioBanco =
                usuarioRepository.findByEmail(usuario.getEmail());

        if(usuarioBanco == null){
            return "Usuário não encontrado";
        }

        if(!usuarioBanco.getSenha()
                .equals(usuario.getSenha())){

            return "Senha incorreta";
        }

        usuarioLogado = usuarioBanco;

        return "Login realizado";
    }

    // LOGADO
    public Usuario logado(){

        return usuarioLogado;
    }
}