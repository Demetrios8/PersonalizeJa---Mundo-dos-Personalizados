package com.personalizeja.produto.mapper;

import org.springframework.stereotype.Component;

import com.personalizeja.produto.dto.ProdutoRequest;
import com.personalizeja.produto.dto.ProdutoResponse;
import com.personalizeja.produto.entity.Produto;

@Component
public class ProdutoMapper {

    public Produto paraEntidade(ProdutoRequest r) {
        return new Produto(r.getNome(), r.getDescricao(), r.getPreco(), r.getCodigoBarras());
    }

    public ProdutoResponse paraResponse(Produto p) {
        return new ProdutoResponse(p.getId(), p.getNome(), p.getDescricao(), p.getPreco(),
                p.getCodigoBarras(), p.getDataFabricacao(), p.isAtivo());
    }
}