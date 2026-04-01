package com._3dm.security.controller;

import com._3dm.security.DTO.Request.UsuarioRequestDTO;
import com._3dm.security.Service.UsuarioSevice;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequestMapping("users")
@RestController
public class UsuarioController {

    private final UsuarioSevice usuarioSevice;

    public UsuarioController(UsuarioSevice usuarioSevice) {
        this.usuarioSevice = usuarioSevice;
    }


    @PostMapping
    public ResponseEntity<?> criarUsuario(@RequestBody UsuarioRequestDTO dto){
        return ResponseEntity.ok(usuarioSevice.criarUsuario(dto));
    }
}
