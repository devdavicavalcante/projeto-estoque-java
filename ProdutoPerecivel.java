public class ProdutoPerecivel extends Produto {
    private int diasParaVencer;

    public ProdutoPerecivel(String nome, double preco, int quantidade, int diasParaVencer){
        super(nome, preco, quantidade);
        this.diasParaVencer = diasParaVencer;
    }

    @Override
    public double calcularValorEstoque(){
        if (diasParaVencer < 10){
            return preco * quantidade * 0.8;
        }
        return preco * quantidade;
    }
}
