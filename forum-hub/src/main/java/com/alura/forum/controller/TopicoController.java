package com.alura.forum.controller;


import com.alura.forum.dto.TopicDtos;
import com.alura.forum.service.TopicoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController @RequestMapping("/topicos")
public class TopicoController {

  private final TopicoService topicoService;
  public TopicoController(TopicoService topicoService) {
        this.topicoService = topicoService;
  }

  @GetMapping
  public ResponseEntity<List<TopicDtos.Response>> list() {
      return ResponseEntity.ok(topicoService.listAll());
  }

  @GetMapping("/{id}")
  public ResponseEntity<TopicDtos.Response> one(@PathVariable("id") Long id) {
      return ResponseEntity.ok(topicoService.getById(id));
  }

  @PostMapping
  public ResponseEntity<TopicDtos.Response> create(@RequestBody @Valid TopicDtos.Create dto, Authentication auth) {
      return ResponseEntity.ok(topicoService.create(dto, auth));
  }

  @PutMapping("/{id}")
  public ResponseEntity<TopicDtos.Response> update(@PathVariable("id") Long id, @RequestBody @Valid TopicDtos.Update dto, Authentication auth) {
      return ResponseEntity.ok(topicoService.update(id, dto, auth));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable("id") Long id, Authentication auth) {
      topicoService.delete(id, auth);
      return ResponseEntity.ok().build();
  }

}
