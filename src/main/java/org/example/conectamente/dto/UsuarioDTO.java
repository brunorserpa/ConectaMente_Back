package org.example.conectamente.dto;

import lombok.Data;
import org.example.conectamente.enums.TipoUsuario;

@Data
public class UsuarioDTO {
    private String nome;
    private String email;
    private String senha;
    private TipoUsuario tipo;
}
