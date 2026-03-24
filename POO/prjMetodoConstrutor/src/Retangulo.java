

/**
 *
 * @author diego
 */
public class Retangulo {
    private double altura;
    private double base;
    private String unidadeDeMedida;
    
    //implementação do método construtor: 
    
    public Retangulo (String uniMed){
        unidadeDeMedida = uniMed;
        
    }
    public String getUnidadeMedida() {
        return (unidadeDeMedida);
}
    
    
    public void setAltura(double a) { //aqui a variavel (double a) é local só existe enquanto o método estiver ativo.
        altura = a; //nesse momento altura passa a armazenar o conteúdo dado da variável a.
    }
    
    public double getAltura() {
        return(altura);
    }
    
    public void setBase(double b) {
        base = b;
    }
    
    public double getBase() {
        return(base);
    }
    
    public double calcArea() {
        return(altura * base);
    }
    
    public double calcPerimetro() {
        return (2 * (altura + base));
    }
    
    public double calcDiagonal() {
        
        return (Math.sqrt(Math.pow(altura,2)+ Math.pow(base,2)));
    }
} //fim da classe
