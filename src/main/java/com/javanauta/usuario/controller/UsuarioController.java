package com.javanauta.usuario.controller;

@RestController
@RequestMapping
@RequiredArgsConstructor

public class UsuarioController {

    private final UsuarioService usuarioservice;

    @PostMapping
    public ResponseEntity<UsuarioDTO> salvaUsuario(@RequestBody UsuarioDTO usuarioDTO){
        return ResponseEntity.ok(usuarioService.salvaUsuario(usuarioDTO));

    }
}
