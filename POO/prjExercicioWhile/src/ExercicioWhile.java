/**
 *
 * @author diego
 */
public class ExercicioWhile {
    
    public static void main(String[] args) {
        int x = 0;
        
        while(x <=50) {
            System.out.println("O valor " + x + " e menor que 50");
            x = (int) (Math.random() * 100);
        }
        System.out.println("O valor " + x + " e maior ou igual a 50");
    }
    
}
