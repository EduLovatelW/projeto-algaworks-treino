package br.com.eduardolovatel.projetoalgaworkstreino;

import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import java.util.List;

@Stateless
public class ProdutoFacadeImpl implements ProdutoFacade {
    @Inject
    private ProdutoDAO dao;

    @Override
    public void salvar(Produto produto) {
        if (produto.getNome() != null && !produto.getNome().isEmpty()) {
            dao.salvar(produto);
        }
    }

    @Override
    public void excluir(Produto produto) {
        dao.excluir(produto);
    }

    @Override
    public List<Produto> obterCatalogo() {
        return dao.listarTodos();
    }
}