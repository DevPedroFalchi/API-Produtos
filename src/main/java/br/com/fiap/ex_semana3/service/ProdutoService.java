package br.com.fiap.ex_semana3.service;

import br.com.fiap.ex_semana3.exceptions.ResourceNotFoundException;
import br.com.fiap.ex_semana3.model.Produto;
import br.com.fiap.ex_semana3.repository.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    public List<Produto> findAll() {
        return produtoRepository.findAll();
    }

    public Produto findById(Long id) {
        return produtoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Produto não encontrado: " + id));
    }

    public Produto save(Produto produto) {
        return produtoRepository.save(produto);
    }

    public void delete(Long id) {
        if (!produtoRepository.existsById(id)) {
            throw new ResourceNotFoundException("Produto não encontrado: " + id);
        }
        produtoRepository.deleteById(id);
    }

    public Produto update(Long id, Produto produto) {
        Produto existente = findById(id);
        existente.setNome(produto.getNome());
        existente.setPreco(produto.getPreco());
        existente.setQuantidadeEmEstoque(produto.getQuantidadeEmEstoque());
        existente.setCor(produto.getCor());
        return produtoRepository.save(existente);
    }

    public Produto patch(Long id, Produto produto) {
        Produto existente = findById(id);
        if (produto.getNome() != null) existente.setNome(produto.getNome());
        if (produto.getPreco() != null) existente.setPreco(produto.getPreco());
        if (produto.getQuantidadeEmEstoque() != null) existente.setQuantidadeEmEstoque(produto.getQuantidadeEmEstoque());
        if (produto.getCor() != null) existente.setCor(produto.getCor());
        return produtoRepository.save(existente);
    }
}