package br.com.eduardolovatel.projetoalgaworkstreino;

import java.util.List;

public interface ProdutoFacade {
    void salvar(Produto produto);
    void excluir(Produto produto);
    List<Produto> obterCatalogo();
}