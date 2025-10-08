package org.kr.exrestclient.desafio.usuario;

import feign.Response;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuario")
public class UsuarioController {

    private final UsuarioClientFeign usuarioClientFeign;

    public UsuarioController(final UsuarioClientFeign usuarioClientFeign) {
        this.usuarioClientFeign = usuarioClientFeign;
    }

    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/todos")
    public @ResponseBody List<UsuarioDto> getByAll() {
        System.out.println("/usuario/todos");
        return this.usuarioClientFeign.getTodos();
    }


}
