package classes;
public class    Produto {

    //Atributos
    public String nome;
    public String descricao;
    public double preco;
    public double desconto = 10;

    // Métodos
    // Temos 4 tipos de metodos a saber:
    /*
    SEM_SEM: Sem parâmetros de entrada e sem parâmetro de retorno
        SEM_COM: Sem parâmetros de entrada e com parâmetro de retorno
        COM_SEM: Com parâmetros de entrada e sem parâmetro de retorno
        COM_COM: Com parâmetros de entrada e com parâmetro de retorno
        Sintaxe:
        public TIPO_RETORNO nomeDoMetodo(paramn1, param2, param3, ...) { }
        private TIPO_RETORNO nomeDoMetodo (param1, param2, param3, ...) { }
        protected TIPO_RETORNO nomeDOMetodo(param1, param2, param3, ... ) { }
        Exemplo: Vamos criar uma lógica para calcular um percentual de desconto para o produto,
        o objetivo aqui é conhecer os 4 tipos de métodos, logo, vamos trabalhar a mesma lógica para
        todos os tipos.
           */
    // SEM_SEM
    // Observação: void é "Mudo" -> Significa que o metodo não tem retorno
    public void calcularDescontoSemSem() {
        double precoComDesconto = preco * (1 - desconto / 100);
        System.out.format("O valor com desconto de %.2f é R$ %.2f\n ", desconto, precoComDesconto);
    }
    //COM_COM
    public double calcularDescontoComCom(double desconto) {
        double precoComDesconto = preco * (1 - desconto / 100);
        System.out.format("O valor com desconto de %.2f é R$ %.2f\n ", desconto, precoComDesconto);
        return precoComDesconto;
    }
    //COM_SEM

    public void calcularDescontoCOmSem ( double desconto) {
        double precoComDesconto = preco * (1 - desconto / 100);
        System.out.format("O valor com desconto de %.2f é R$ %.2f\n ", desconto, precoComDesconto);

      public
       


    }

}