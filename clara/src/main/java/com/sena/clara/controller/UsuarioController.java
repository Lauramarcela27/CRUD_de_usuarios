package com.sena.clara.controller;

import com.sena.clara.dto.UsuarioRequestDTO;
import com.sena.clara.dto.UsuarioResponseDTO;
import com.sena.clara.service.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/usuarios") 
public class UsuarioController {
    private final UsuarioService usuarioService;

    @PostMapping("crear")
    public ResponseEntity<UsuarioResponseDTO> crearUsuario(@RequestBody UsuarioRequestDTO usuarioRequestDTO){
        UsuarioResponseDTO response = usuarioService.crearUsuario(usuarioRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("Listarusuarios")
    public ResponseEntity<List<UsuarioResponseDTO> listarUsuarios(){
        List<UsuarioRequestDTO> response = usuarioService.ListarUsuarios();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    //hacer agregar y eliminar//

     @GetMapping("agregar usuario")
    public ResponseEntity<UsuarioResponseDTO> obtenerUsuarioPorId(@PathVariable Long id){
        UsuarioResponseDTO response = usuarioService.obtenerUsuarioPorId(id);
        
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    
    @DeleteMapping("eliminar usuario")
    public ResponseEntity<Void> eliminarUsuario(@PathVariable Long id){
        usuarioService.eliminarUsuario(id);
        
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
    

