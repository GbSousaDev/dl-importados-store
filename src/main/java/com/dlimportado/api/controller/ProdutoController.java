package com.dlimportado.api.controller;

import com.dlimportado.api.model.Produto;
import com.dlimportado.api.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/produtos")
@CrossOrigin(origins = "*")
public class ProdutoController {

    @Autowired
    private ProdutoRepository produtoRepository;

    // GET: Listar produtos (Cadastra dados iniciais se estiver vazio)
    @GetMapping
    public List<Produto> listarProdutos() {
        if (produtoRepository.count() == 0) {
            produtoRepository.save(new Produto(null, "iPhone 15 Pro Max", "Smartphones", 7499.00, "https://images.unsplash.com/photo-1695048133142-1a20484d2569", "Lacrado, 256GB, Cor Titânio Natural"));
            produtoRepository.save(new Produto(null, "Xiaomi Redmi Note 13", "Smartphones", 1499.00, "https://images.unsplash.com/photo-1598327105666-5b89351aff97", "128GB, Câmera Tripla, Novo"));
            produtoRepository.save(new Produto(null, "JBL Charge 5", "Áudio", 899.00, "https://images.unsplash.com/photo-1608043152269-423dbba4e7e1", "À prova d'água, Som Potente Original"));
        }
        return produtoRepository.findAll();
    }

    // GET por ID
    @GetMapping("/{id}")
    public ResponseEntity<Produto> buscarPorId(@PathVariable Long id) {
        return produtoRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST: Criar novo produto
    @PostMapping
    public Produto criarProduto(@RequestBody Produto produto) {
        return produtoRepository.save(produto);
    }

    // PUT: Atualizar produto
    @PutMapping("/{id}")
    public ResponseEntity<Produto> atualizarProduto(@PathVariable Long id, @RequestBody Produto detalhes) {
        return produtoRepository.findById(id)
                .map(produto -> {
                    produto.setNome(detalhes.getNome());
                    produto.setCategoria(detalhes.getCategoria());
                    produto.setPreco(detalhes.getPreco());
                    produto.setImagemUrl(detalhes.getImagemUrl());
                    produto.setDescricao(detalhes.getDescricao());
                    return ResponseEntity.ok(produtoRepository.save(produto));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE: Excluir produto
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarProduto(@PathVariable Long id) {
        return produtoRepository.findById(id)
                .map(produto -> {
                    produtoRepository.delete(produto);
                    return ResponseEntity.noContent().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}
