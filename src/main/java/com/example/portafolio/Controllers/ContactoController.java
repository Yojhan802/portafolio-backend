package com.example.portafolio.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.portafolio.Dto.ContactoDTO;
import com.example.portafolio.Services.EmailService;

@RestController
@RequestMapping("/api/contacto")
@CrossOrigin("${cors.origen}")
public class ContactoController {

    @Autowired
    private EmailService emailService;

    @Value("${contacto.destino}")
    private String destino;

    @PostMapping("/recibir")
    public ResponseEntity<String> recibirMensaje(@RequestBody ContactoDTO contacto) {

        if (contacto.getMensaje() == null || contacto.getMensaje().length() < 5) {
            return ResponseEntity.badRequest().body("El mensaje es demasiado corto");
        }

        if (contacto.getWebsite() != null && !contacto.getWebsite().isBlank()) {
            // Campo honeypot: si viene lleno, es un bot. Respondemos OK sin enviar nada.
            return ResponseEntity.ok("Mensaje recibido correctamente ✅");
        }

        emailService.enviarCorreo(
                destino,
                "Nuevo mensaje de " + contacto.getNombre() + " — " + contacto.getAsunto(),
                contacto.getMensaje(),
                contacto.getEmail()
        );

        return ResponseEntity.ok("Mensaje recibido correctamente ✅");
    }
}
