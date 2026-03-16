package br.com.fiap.CP1_Microservice_API1.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping ("Pacientes")

public class ConsultorioVeterinarioController {
@GetMapping("Caninos")
public String chamarCaninos(){
    return "Cachorros";
}

@GetMapping ("Felinos")
    public String chamarFelinos(){
        return "gato";
    }



}
