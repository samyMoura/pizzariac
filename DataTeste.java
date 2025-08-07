import classes.Data;


public class DataTeste {


    public static void main(String[] args) {

    }

    Data d1 = new Data
    dia:10;
    mes:"maio";
    ano:2025);

    // Criando mais um objeto da forma tradicional,
    // ou seja, com o construtor padrão
    Data d2 = new Data();
    d2.dia =(25);
    d2.mes =("julho");
    d2.ano =(2024);

    Data d3 = new Data();
    d2.dia =(20);
    d2.mes =("Novembro");
    d2.ano =(2025);


    // Exibir a Data 1 "d1"
       System.out.println("Data 1: "+d1.getDia() +"/"+d1.setMes()  +"/"+d1.ano);
       System.out.println("Data 2: "+d2.getDia() +"/"+d2.setMes() +"/"+d2.ano);

       // Exibir usando o método de formatacão de data
    System.out.println("Data 1: " + d1.obterDataFormatada());
    System.out.println("Data 2: " + d2.obterDataFormatada());
    System.out.println("Data 3: " + d2.obterDataFormatada());
    




    }
}
