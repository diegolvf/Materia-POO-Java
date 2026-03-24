
import java.util.Scanner;

/**
 *
 * @author diego
 */
public class Aplic {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        double medAlt, medBase;
        
        System.out.println("Digite a medida da altura do retângulo: ");
        medAlt = entrada.nextDouble(); // em C e essa linha ficaria assim: scanf("%lf, &medAlt);
        
        System.out.println("Digite a medida da base do triângulo: ");
        medBase = entrada.nextDouble();
        
        Retangulo objRet = new Retangulo();
        objRet.setAltura(medAlt);
        objRet.setBase(medBase);
        
        System.out.println("Medida da altura do retângulo: " + objRet.getAltura());
        System.out.println("Medida da base do retângulo: " + objRet.getBase());
        System.out.println("Medida da área do retângulo: " + objRet.calcArea());
        System.out.println("Medida do perimetro do retangulo: " + objRet.calcPerimetro());
        System.out.println("Medida da diagonal do retangulo: " + objRet.calcDiagonal());
    }
    
}
