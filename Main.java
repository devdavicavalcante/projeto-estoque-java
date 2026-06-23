import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        
        Scanner sc = new Scanner(System.in);
        ArrayList<Produto> estoque = new ArrayList<>();

        int opcao;

        do{
            System.out.println("\n==== CONTROLE DE ESTOQUE ====");   
            System.out.println("1- Cadastrar Produto Comum");
            System.out.println("2- Cadastras Produto Perecivel");
            System.out.println("3- Cadastrar Produto Importado");
            System.out.println("5- Valor total do Estoque");
            System.out.println("0- Sair");

            System.out.println("Opcao: ");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                       sc.nextLine();
                       
                       System.out.println("Nome: ");
                       String nome = sc.nextLine();

                       System.out.println("Preco: ");
                       double preco = sc.nextDouble();

                       System.out.println("Quantidade: ");
                       int quantidade = sc.nextInt();

                       estoque.add(new ProdutoComum(nome, preco, quantidade));

                       System.out.println("Produto cadastrado com sucesso!");
                    break;
                case 2:
                        sc.nextLine();

                        System.out.println("Nome: ");
                        nome = sc.nextLine();

                        System.out.println("Preco: ");
                        preco = sc.nextDouble();

                        System.out.println("Quantidade: ");
                        quantidade = sc.nextInt();

                        System.out.println("Dias para vencer: ");
                        int dias = sc.nextInt();

                        estoque.add(new ProdutoPerecivel(nome, preco, quantidade, dias));

                        System.out.println("Produto cadastrado com sucesso!");
                    break;
                case 3:
                        sc.nextLine();

                        System.out.println("Nome");
                        nome = sc.nextLine();

                        System.out.println("Preco: ");
                        preco = sc.nextDouble();

                        System.out.println("Quantidade: ");
                        quantidade = sc.nextInt();

                        System.out.println("Taxa de Importacao: ");
                        double taxa = sc.nextDouble();

                        estoque.add(new ProdutoImportado(nome, preco, quantidade, taxa));

                        System.out.println("Produto cadastrado com sucesso!");
                    break;
                case 4:
                        if (estoque.isEmpty()){
                            System.out.println("Nenhum produto cadastrado!");
                        }
                        else{
                            for(Produto p: estoque){
                                p.exibirDados();

                                System.out.println("Valor em estoque: R$ " + p.calcularValorEstoque());

                                System.out.println("-----------");
                            }
                        }
                    break;
                case 5:
                        double total = 0;

                        for (Produto p: estoque){
                            total += p.calcularValorEstoque();
                        }

                        System.out.println("Valor total do estoque: R$ " + total);
                        
                    break;
                case 0:
                    System.out.println("Fechando o programa...");
                    break;    
            
                default:
                    System.out.println("Opcao invalida! Tente novamente.");
            }
        } while (opcao != 0); 
            
        sc.close();
    }
}
