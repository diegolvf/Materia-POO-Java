/**
 *
 * @author diego
 */
public class Circulo {
    
    private String unidadeDeMedida;
    
    public Circulo (String uniMed) {
        unidadeDeMedida = uniMed;
    }
    
    private double raio;
    
    public void setRaio(double r){
        raio = r;
    }
    
    public String getunidadeDeMedida() {
        return(unidadeDeMedida);
    }
    
    public double getRaio() {
        return (raio);
    }
    
    public double calcArea(){
        return (Math.pow(raio,2) * Math.PI);
    }
    
    public double calcPerimetro() {
        return 2 * Math.PI * raio;
    }
    
    public double calcDiametro () {
        return 2*raio;
    }
}
