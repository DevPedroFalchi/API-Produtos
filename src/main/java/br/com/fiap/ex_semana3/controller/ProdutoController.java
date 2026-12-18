package br.com.fiap.ex_semana3.controller;

import br.com.fiap.ex_semana3.dto.ProdutoRequest;
import br.com.fiap.ex_semana3.dto.ProdutoResponse;
import br.com.fiap.ex_semana3.mapper.ProdutoMapper;
import br.com.fiap.ex_semana3.model.Produto;
import br.com.fiap.ex_semana3.service.ProdutoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/produtos")
public class ProdutoController {

    private final ProdutoService produtoService;

    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    @GetMapping
    public ResponseEntity<List<ProdutoResponse>> findAll() {
        List<Produto> all = produtoService.findAll();
        return ResponseEntity.ok(ProdutoMapper.toResponse(all));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProdutoResponse> findById(@PathVariable Long id) {
        Produto produto = produtoService.findById(id);
        return ResponseEntity.ok(ProdutoMapper.toResponse(produto));
    }

    @PostMapping
    public ResponseEntity<ProdutoResponse> save(@RequestBody @Valid ProdutoRequest request) {
        Produto salvo = produtoService.save(ProdutoMapper.toModel(request));
        return ResponseEntity
                .created(URI.create("/api/produtos/" + salvo.getId()))
                .body(ProdutoMapper.toResponse(salvo));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProdutoResponse> update(@PathVariable Long id,
                                                  @RequestBody @Valid ProdutoRequest request) {
        Produto atualizado = produtoService.update(id, ProdutoMapper.toModel(request));
        return ResponseEntity.ok(ProdutoMapper.toResponse(atualizado));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ProdutoResponse> patch(@PathVariable Long id,
                                                 @RequestBody ProdutoRequest request) {
        Produto atualizado = produtoService.patch(id, ProdutoMapper.toModel(request));
        return ResponseEntity.ok(ProdutoMapper.toResponse(atualizado));
    }
}