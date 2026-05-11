package com.mobiledisciplina.service;

import com.mobiledisciplina.dto.JogoDTO;
import com.mobiledisciplina.entity.Jogo;
import com.mobiledisciplina.repository.JogoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class JogoService {

    private final JogoRepository jogoRepository;

    public JogoService(JogoRepository jogoRepository) {
        this.jogoRepository = jogoRepository;
    }

    public List<JogoDTO> listarTodos() {
        return jogoRepository.findAll()
                .stream()
                .map(this::entityToDTO)
                .collect(Collectors.toList());
    }

    public JogoDTO buscarPorId(Long id) {
        return jogoRepository.findById(id)
                .map(this::entityToDTO)
                .orElse(null);
    }

    public JogoDTO criar(JogoDTO jogoDTO) {
        Jogo jogo = dtoToEntity(jogoDTO);
        Jogo saved = jogoRepository.save(jogo);
        return entityToDTO(saved);
    }

    public JogoDTO atualizar(Long id, JogoDTO jogoDTO) {
        return jogoRepository.findById(id).map(jogo -> {
            jogo.setNome(jogoDTO.getNome());
            jogo.setTipo(jogoDTO.getTipo());
            jogo.setNota(jogoDTO.getNota());
            jogo.setReview(jogoDTO.getReview());
            Jogo updated = jogoRepository.save(jogo);
            return entityToDTO(updated);
        }).orElse(null);
    }

    public boolean deletar(Long id) {
        if (jogoRepository.existsById(id)) {
            jogoRepository.deleteById(id);
            return true;
        }
        return false;
    }

    private JogoDTO entityToDTO(Jogo jogo) {
        return new JogoDTO(
                jogo.getId(),
                jogo.getNome(),
                jogo.getTipo(),
                jogo.getNota(),
                jogo.getReview()
        );
    }

    private Jogo dtoToEntity(JogoDTO dto) {
        Jogo jogo = new Jogo();
        jogo.setId(dto.getId());
        jogo.setNome(dto.getNome());
        jogo.setTipo(dto.getTipo());
        jogo.setNota(dto.getNota());
        jogo.setReview(dto.getReview());
        return jogo;
    }

}
