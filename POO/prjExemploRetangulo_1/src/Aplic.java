/**
 *
 * @author diego
 */
public class Aplic {
    public static void main(String[] args) {
        //definição do ponteiro para um objeto de uma classe
        Retangulo objRet; // ---> criação do ponteiro, passando a classe ao qual ele pertence. 
        
        //instanciação(alocação) de um objeto da classe retângulo;
        objRet = new Retangulo();
        
        //Passagem de mensagens
        objRet.setAltura(5.0);
        objRet.setBase(8.0);
        
        System.out.println("Medida da altura do retângulo: " + objRet.getAltura());
        System.out.println("Medida da base do retângulo: " + objRet.getBase());
        System.out.println("Medida da área do retângulo: " + objRet.calcArea());
        System.out.println("Medida do perimetro do retangulo: " + objRet.calcPerimetro());
        System.out.println("Medida da diagonal do retangulo: " + objRet.calcDiagonal());
       
        //Criando um novo objeto:
        
        Retangulo objRet1 = new Retangulo(); //simplificando o código.
        objRet1.setAltura (3.0);
        objRet1.setBase (4.0);
        
        System.out.println("\n\nMedida da altura do retângulo: " + objRet1.getAltura());
        System.out.println("Medida da base do retângulo: " + objRet1.getBase());
        System.out.println("Medida da área do retângulo: " + objRet1.calcArea());
        System.out.println("Medida do perimetro do retangulo: " + objRet1.calcPerimetro());
        System.out.println("Medida da diagonal do retangulo: " + objRet1.calcDiagonal());
    }  
}
