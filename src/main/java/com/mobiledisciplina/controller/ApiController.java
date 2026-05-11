package com.mobiledisciplina.controller;

import com.mobiledisciplina.dto.JogoDTO;
import com.mobiledisciplina.dto.LoginRequest;
import com.mobiledisciplina.dto.LoginResponse;
import com.mobiledisciplina.service.AuthService;
import com.mobiledisciplina.service.JogoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping
@CrossOrigin(origins = "*")
public class ApiController {

    private final AuthService authService;
    private final JogoService jogoService;

    public ApiController(AuthService authService, JogoService jogoService) {
        this.authService = authService;
        this.jogoService = jogoService;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
        String token = authService.authenticate(request);
        if (token != null) {
            return ResponseEntity.ok(new LoginResponse(token));
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
    }

    @GetMapping("/jogos")
    public ResponseEntity<List<JogoDTO>> listarJogos() {
        List<JogoDTO> jogos = jogoService.listarTodos();
        return ResponseEntity.ok(jogos);
    }

    @GetMapping("/jogos/{id}")
    public ResponseEntity<JogoDTO> buscarJogo(@PathVariable Long id) {
        JogoDTO jogo = jogoService.buscarPorId(id);
        if (jogo != null) {
            return ResponseEntity.ok(jogo);
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping("/jogos")
    public ResponseEntity<JogoDTO> criarJogo(@RequestBody JogoDTO jogoDTO) {
        JogoDTO created = jogoService.criar(jogoDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/jogos/{id}")
    public ResponseEntity<JogoDTO> atualizarJogo(@PathVariable Long id, @RequestBody JogoDTO jogoDTO) {
        JogoDTO updated = jogoService.atualizar(id, jogoDTO);
        if (updated != null) {
            return ResponseEntity.ok(updated);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/jogos/{id}")
    public ResponseEntity<Void> deletarJogo(@PathVariable Long id) {
        if (jogoService.deletar(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

}
