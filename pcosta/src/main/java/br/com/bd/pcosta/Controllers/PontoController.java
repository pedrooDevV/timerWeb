package br.com.bd.pcosta.Controllers;

import br.com.bd.pcosta.DTO.UsuarioDTO;
import br.com.bd.pcosta.Service.PontoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ponto")
public class PontoController {


    @Autowired
    PontoService pontoService;

    public ResponseEntity<Object> baterPonto(UsuarioDTO usuarioDTO){
        return null;
    }

}
