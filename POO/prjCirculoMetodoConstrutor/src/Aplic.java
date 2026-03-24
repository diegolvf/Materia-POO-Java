import java.util.Scanner;

/**
 *
 * @author diego
 */
public class Aplic {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String unidade;
        
        System.out.print("Digite a unidade de medida: ");
        unidade = entrada.next();
        
        System.out.print("Digite a medida do raio do circulo: ");
        double medRaio = entrada.nextDouble();
        
        Circulo objCirc = new Circulo(unidade);
        objCirc.setRaio(medRaio);
        
        
        System.out.println("Raio: " + objCirc.getRaio() + objCirc.getunidadeDeMedida());
        System.out.println("Área: " + objCirc.calcArea() + "m²");
        System.out.println("Perímetro: " + objCirc.calcPerimetro() + objCirc.getunidadeDeMedida());
        System.out.println("Diâmetro: " + objCirc.calcDiametro() + objCirc.getunidadeDeMedida());
    }
}
