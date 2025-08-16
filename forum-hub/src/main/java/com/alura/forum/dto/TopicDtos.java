package com.alura.forum.dto;


import com.alura.forum.domain.Topico;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.Instant;


public class TopicDtos {
  public record Create(@NotBlank @Size(max=140) String titulo, @NotBlank String mensagem, @NotBlank @Size(max=80) String curso) {}

  public record Update(@NotBlank @Size(max=140) String titulo, @NotBlank String mensagem) {}

  public record Response(Long id, String titulo, String mensagem, String curso, Instant dataCriacao, String autor){
      public static Response of(Topico t){
          return new Response(t.getId(), t.getTitulo(), t.getMensagem(), t.getCurso(), t.getDataCriacao(), t.getAutor().getUsername());
      }
  }
}
