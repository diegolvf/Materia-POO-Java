/**
 *
 * @author diego
 */
public class Aluno {
    
    private int ra;
    private double ntpvr1;
    private double ntpvr2;
    private double trab1;
    private double trab2;

    public int getRa() {
        return ra;
    }

    public double getNtpvr1() {
        return ntpvr1;
    }

    public double getNtpvr2() {
        return ntpvr2;
    }

    public double getTrab1() {
        return trab1;
    }

    public double getTrab2() {
        return trab2;
    }

    public void setRa(int ra) {
        this.ra = ra;
    }

    public void setNtpvr1(double ntpvr1) {
        this.ntpvr1 = ntpvr1;
    }

    public void setNtpvr2(double ntpvr2) {
        this.ntpvr2 = ntpvr2;
    }

    public void setTrab1(double trab1) {
        this.trab1 = trab1;
    }

    public void setTrab2(double trab2) {
        this.trab2 = trab2;
    }
    
    
    public double calcMediaProva() {
        return (0.75 * (ntpvr1 + 2 * ntpvr2) /3 );
    }
    
    public double calcMediaTrab() {
        return (0.25 * (trab1 + trab2) / 2);
    }
    
    public double calcMediaFinal() {
        return (calcMediaProva() + calcMediaTrab());
    }
}

//Um método pode fazer a chamada de outro método se eles estiverem na mesma classe.
//ou através do mecanismo de herança
