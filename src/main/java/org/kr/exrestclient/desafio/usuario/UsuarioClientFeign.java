package org.kr.exrestclient.desafio.usuario;

import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class UsuarioClientFeign {

    private final UsuarioClient usuarioClient;

    public UsuarioClientFeign(final UsuarioClient usuarioClient) {
        this.usuarioClient = usuarioClient;
    }

    public List<UsuarioDto> getTodos() {
        return this.usuarioClient.getTodos();
    }
}
