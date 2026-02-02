package br.com.eduardolovatel.projetoalgaworkstreino;

import java.util.List;

public interface ProdutoDAO {
    void salvar(Produto produto);
    void excluir(Produto produto);
    List<Produto> listarTodos();
}