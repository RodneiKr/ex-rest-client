package org.kr.exrestclient.desafio.usuario;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@FeignClient(name="usuarioClient", url = "http://localhost:8080/usuario")
public interface UsuarioClient {

    @GetMapping("/TODOS")
    List<UsuarioDto> getTodos();

    @GetMapping
    ResponseEntity<List<UsuarioDto>> getTodosEntity();

    @PostMapping
    ResponseEntity<UsuarioDto> post(final UsuarioDto user);
}
