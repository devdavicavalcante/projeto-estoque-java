public class ProdutoImportado extends Produto {
    private double taxaImportacao;

    public ProdutoImportado(String nome, double preco, int quantidade, double taxaImportacao){
        super (nome, preco, quantidade);
        this.taxaImportacao = taxaImportacao;
    }

    @Override
    public double calcularValorEstoque(){
        return (preco + taxaImportacao) * quantidade;
    }
}
