package com.alura.forum.service;


import com.alura.forum.domain.Topico;
import com.alura.forum.domain.Usuario;
import com.alura.forum.dto.TopicDtos;
import com.alura.forum.repository.TopicoRepository;
import com.alura.forum.repository.UsuarioRepository;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import java.util.List;


@Service
public class TopicoService {
    private final TopicoRepository topicoRepository;
    private final UsuarioRepository usuarioRepository;

    public TopicoService(TopicoRepository tRepo, UsuarioRepository uRepo){
        this.topicoRepository=tRepo;
        this.usuarioRepository=uRepo;
    }

    public List<TopicDtos.Response> listAll() {
        return topicoRepository.findAll().stream().map(TopicDtos.Response::of).toList();
    }

    public TopicDtos.Response getById(Long id) {
        var t = topicoRepository.findById(id).orElseThrow(()-> new RuntimeException("Tópico não encontrado"));
        return TopicDtos.Response.of(t);
    }

    public TopicDtos.Response create(TopicDtos.Create dto, Authentication auth){
        Usuario autor = usuarioRepository.findByUsername(auth.getName()).orElseThrow(()-> new RuntimeException("Usuário não encontrado"));
        var t = new Topico(dto.titulo(), dto.mensagem(), dto.curso(), autor);
        t = topicoRepository.save(t);
        return TopicDtos.Response.of(t);
    }

    public TopicDtos.Response update(Long id, TopicDtos.Update dto, Authentication auth) {
        var t = topicoRepository.findById(id).orElseThrow(()-> new RuntimeException("Tópico não encontrado"));

        if(!t.getAutor().getUsername().equals(auth.getName())) throw new AccessDeniedException("Você não é o autor deste tópico");

        t.setTitulo(dto.titulo());
        t.setMensagem(dto.mensagem());
        t = topicoRepository.save(t);
        return TopicDtos.Response.of(t);
    }
    public void delete(Long id, Authentication auth) {
        var t = topicoRepository.findById(id).orElseThrow(()-> new RuntimeException("Tópico não encontrado"));

        if(!t.getAutor().getUsername().equals(auth.getName())) throw new AccessDeniedException("Você não é o autor deste tópico");

        topicoRepository.delete(t);
    }
}
