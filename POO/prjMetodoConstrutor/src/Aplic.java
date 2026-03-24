
import java.util.Scanner;

/**
 *
 * @author diego
 */
public class Aplic {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        double medAlt, medBase;
        String unidade;
        
        System.out.println("Digite a unidade de medida do retângulo: ");
        unidade = entrada.next();
        
        //instanciação do objeto da classe retângulo 
        //e a chamada do método construtor.
        Retangulo objRet = new Retangulo(unidade);
        
        
        System.out.println("Digite a medida da altura do retângulo: ");
        medAlt = entrada.nextDouble(); // em C e essa linha ficaria assim: scanf("%lf, &medAlt);
        
        System.out.println("Digite a medida da base do triângulo: ");
        medBase = entrada.nextDouble();
        
        
        objRet.setAltura(medAlt);
        objRet.setBase(medBase);
        
        System.out.println("Medida da altura do retângulo: " + objRet.getAltura() + objRet.getUnidadeMedida());
        System.out.println("Medida da base do retângulo: " + objRet.getBase() + objRet.getUnidadeMedida());
        System.out.println("Medida da área do retângulo: " + objRet.calcArea() + "²");
        System.out.println("Medida do perimetro do retangulo: " + objRet.calcPerimetro() + objRet.getUnidadeMedida());
        System.out.println("Medida da diagonal do retangulo: " + objRet.calcDiagonal() + objRet.getUnidadeMedida());
        System.out.println("Unidade de Medida: " + objRet.getUnidadeMedida());
    }
    
}
