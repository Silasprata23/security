package com._3dm.security.controller;

import com._3dm.security.DTO.UsuarioRequestDTO;
import com._3dm.security.Service.UsuarioSevice;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
public class UsuarioController {

    private final UsuarioSevice usuarioSevice;

    public UsuarioController(UsuarioSevice usuarioSevice) {
        this.usuarioSevice = usuarioSevice;
    }


    @PostMapping("/users")
    public ResponseEntity<?> criarUsuario(@RequestBody UsuarioRequestDTO dto){
        return ResponseEntity.ok(usuarioSevice.criarUsuario(dto));
    }



    @GetMapping("admin")
    public String admin     (){
        return"Acesso ADMIN";
    }

    @GetMapping
    public String eadmin     (){
        return"Acesso ADMIN";
    }
}
