package br.com.eduardolovatel.projetoalgaworkstreino;

import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage; // Adicionado
import jakarta.faces.context.FacesContext; // Adicionado
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import org.primefaces.model.charts.ChartData;
import org.primefaces.model.charts.bar.BarChartDataSet;
import org.primefaces.model.charts.bar.BarChartModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Named
@ViewScoped
public class DashboardControllerBean implements Serializable {

    @Inject
    private ProdutoFacade produtoFacade;

    @Inject
    private FacesContext facesContext; // Injetado para mensagens

    private BarChartModel barModel;
    private Produto produto = new Produto();
    private List<Produto> lista;
    private Double valorTotalEstoque = 0.0;
    private long totalItens = 0;

    @PostConstruct
    public void init() {
        carregarDados();
    }

    public void carregarDados() {
        lista = produtoFacade.obterCatalogo();
        calcularMetricas();
        createBarModel();
    }

    private void calcularMetricas() {
        if (lista == null) return;
        totalItens = lista.size();
        valorTotalEstoque = lista.stream()
                .mapToDouble(p -> {
                    double preco = (p.getPreco() instanceof Number) ? ((Number) p.getPreco()).doubleValue() : 0.0;
                    double qtd = (p.getQuantidade() instanceof Number) ? ((Number) p.getQuantidade()).doubleValue() : 0.0;
                    return preco * qtd;
                }).sum();
    }

    public void salvar() {
        produtoFacade.salvar(produto);
        String msg = (produto.getId() == null) ? "Produto cadastrado!" : "Produto atualizado!";
        produto = new Produto();
        carregarDados();
        facesContext.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, msg, null));
    }

    public void excluir(Produto p) {
        produtoFacade.excluir(p);
        this.produto = new Produto();
        carregarDados();
        facesContext.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_WARN, "Produto removido!", null));
    }

    public void prepararEdicao(Produto p) {
        this.produto = p;
        facesContext.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, "Modo de edição: " + p.getNome(), null));
    }

    public void createBarModel() {
        barModel = new BarChartModel();
        ChartData data = new ChartData();
        BarChartDataSet barDataSet = new BarChartDataSet();
        barDataSet.setLabel("Quantidade em Estoque");

        List<Number> valores = new ArrayList<>();
        List<String> labels = new ArrayList<>();
        List<String> cores = new ArrayList<>();

        for (Produto p : lista) {
            labels.add(p.getNome());
            int qtd = (p.getQuantidade() != null ? p.getQuantidade() : 0);
            valores.add(qtd);
            cores.add(qtd < 5 ? "rgba(255, 99, 132, 0.7)" : "rgba(54, 162, 235, 0.7)");
        }

        barDataSet.setData(valores);
        barDataSet.setBackgroundColor(cores);
        data.addChartDataSet(barDataSet);
        data.setLabels(labels);
        barModel.setData(data);
    }


    public BarChartModel getBarModel() { return barModel; }
    public Produto getProduto() { return produto; }
    public void setProduto(Produto produto) { this.produto = produto; }
    public List<Produto> getLista() { return lista; }
    public Double getValorTotalEstoque() { return valorTotalEstoque; }
    public long getTotalItens() { return totalItens; }
}