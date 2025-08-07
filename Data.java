package classes;

public class Data {

    private int dia;
    private String mes;
    private int ano;



 public Data(int dia, String mes, int ano) {
  this.dia = dia;
  this.mes = mes;
  this.ano = ano;

}


// Recriando o construtor padrão

   public Data(){


     public void setDia(int dia){
         this.dia = dia;
       }
       public int getDia(){
         return this.dia;
       }

       public void setMes (String mes){

                 if(mes.equals("janeiro") ||
                   mes.equals("fevereiro") ||
                   mes.equals("março") ||
                   mes.equals("abril") ||
                   mes.equals("maio") ||
                   mes.equals("junho") ||
                   mes.equals("julho") ||
                   mes.equals("agosto") ||
                   mes.equals("setembro") ||
                   mes.equals("outubro") ||
                   mes.equals("novembro") ||
                   mes.equals("dezembro") ||
                   
         this.mes = mes;
       }
       public String getMes() {
           return mes;

       }
       public void setAno(int ano){
         this.ano = ano;
       }
       public int getAno(){
         return ano;

       }



 // Método para formtação da data

       public String obterDataFormatada() {

           return String.format("%d/%s/%d") dia , mes, ano);

       }


 }