package com.personalizeja.produto.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.personalizeja.exception.RecursoNaoEncontradoException;
import com.personalizeja.exception.RegraNegocioException;
import com.personalizeja.produto.entity.Produto;
import com.personalizeja.produto.repository.ProdutoRepository;

@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    @Transactional
    public Produto cadastrar(Produto produto) {
        String codigo = produto.getCodigoBarras();
        if (codigo != null && produtoRepository.existsByCodigoBarras(codigo)) {
            throw new RegraNegocioException("Já existe produto com esse código de barras");
        }
        return produtoRepository.save(produto);
    }

    @Transactional(readOnly = true)
    public List<Produto> listar() {
        return produtoRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Produto buscarPorId(Long id) {
        return produtoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Produto não encontrado: " + id));
    }

    @Transactional
    public Produto atualizar(Long id, Produto dados) {
        Produto produto = buscarPorId(id);

        produto.atualizarDados(
                dados.getNome(),
                dados.getDescricao(),
                dados.getPreco(),
                dados.getCodigoBarras()
        );

        return produtoRepository.save(produto);
    }

    @Transactional
    public void ativar(Long id) {
        buscarPorId(id).ativar();
    }

    @Transactional
    public void desativar(Long id) {
        buscarPorId(id).desativar();
    }
}