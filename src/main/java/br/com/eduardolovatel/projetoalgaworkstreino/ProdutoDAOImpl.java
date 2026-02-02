package br.com.eduardolovatel.projetoalgaworkstreino;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

@Stateless
public class ProdutoDAOImpl implements ProdutoDAO {
    @PersistenceContext
    private EntityManager em;

    @Override
    public void salvar(Produto produto) {
        em.merge(produto);
        em.flush();
    }

    @Override
    public void excluir(Produto produto) {

        Produto p = em.find(Produto.class, produto.getId());
        if (p != null) {
            em.remove(p);
            em.flush();
        }
    }

    @Override
    public List<Produto> listarTodos() {
        return em.createQuery("select p from Produto p", Produto.class).getResultList();
    }
}