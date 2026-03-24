import java.util.Scanner;

/**
 *
 * @author diego
 */
public class Aplic {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        
        System.out.println("Digite a medida do raio do circulo: ");
        double medRaio = entrada.nextDouble();
        
        Circulo objCirc = new Circulo();
        objCirc.setRaio(medRaio);
        
        
        System.out.println("Raio: " + objCirc.getRaio());
        System.out.println("Área: " + objCirc.calcArea());
        System.out.println("Perímetro: " + objCirc.calcPerimetro());
        System.out.println("Diâmetro: " + objCirc.calcDiametro());
    }
}
