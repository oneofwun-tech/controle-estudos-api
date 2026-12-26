
package br.com.thiagolopes.controleestudos.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/api/hello")
    public Map<String, String> hello() {

        return Map.of(
                "mensagem", "Nossa primeira API REST está funcionando!",
                "status", "sucesso");
    }
}
