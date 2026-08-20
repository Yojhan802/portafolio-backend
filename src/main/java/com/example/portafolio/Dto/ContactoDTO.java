package com.example.portafolio.Dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ContactoDTO {

    private String nombre;
    private String email;
    private String asunto;
    private String mensaje;
    private String website; // campo honeypot: debe llegar vacío

}
