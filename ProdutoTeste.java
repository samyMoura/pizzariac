import classes.Produto;


public class ProdutoTeste {

    public static void main(String[] args) {


        //Criando os objetos

        Produto p1 = new Produto();
        Produto p2 = new Produto();
        Produto p3 = new Produto();

        //Carregando os atributos

        p1.nome = "Televisor sansooong explosao";
        p1.preco = 748.23;
        p1.descricao = "É uma tvzona slk";

        System.out.println("Nome do produto: " + p1.nome);
        System.out.format("O preço é: %.2f\n", p1.preco);
        System.out.println(p1.descricao);


        p2.nome = "Capa do homem de ferro";
        p2.preco = 88.99;
        p2.descricao = "É de ferro";

        System.out.println("Nome do produto: " + p2.nome);
        System.out.format("O preço deste produto é: %.2f\n", p2.preco);
        System.out.println(p2.descricao);


        p3.nome = "Pizzaria";
        p3.preco = 13.22;
        p3.descricao = "É muito grande";


        System.out.println("Nome do produto: " + p3.nome);
        System.out.println("O preço é: " + p3.preco);
        System.out.println(p3.descricao);

        p3.calcularDescontoSemSem();


        Produto p4 = new Produto();
        p4.nome = "Pizza de Muçarela";
        p4.preco = 48.99;
        p4.descricao = "Pizza de Muçarela italiana com bastante tomate";

        double precoComDesconto = p4.calcularDescontoComCom(20);

        System.out.println("Produto 4 Nome: " + p4.nome);
        System.out.println("Produto 4 Preço: " + p4.preco);
        System.out.format("O valor com desconto é R$ %.2f\n " , precoComDesconto);





    }

}
