import java.util.Scanner;

/**
 *
 * @author diego
 */
public class Aplic {
    public static void main(String[] args) {
        Scanner entrada = new Scanner (System.in); //new: comando de instanciação
     
        int ra, menu;
        double ntpvr1, ntpvr2, trab1, trab2;
        Aluno objAluno = new Aluno();
     
        System.out.print("Digite o ra do aluno: ");
        ra = entrada.nextInt();
        while(ra < 0){
            System.out.println("RA inválido, Digite novamente: ");
            ra = entrada.nextInt();
        }
        objAluno.setRa(ra);
            
        System.out.print("Digite a nota da prova 1: ");
        ntpvr1 = entrada.nextDouble();
        objAluno.setNtpvr1(ntpvr1);
        
        System.out.print("Digite a nota da prova 2: ");
        ntpvr2 = entrada.nextDouble();
        objAluno.setNtpvr2(ntpvr2);
        
        System.out.print("Digite a nota do trabalho 1: ");
        trab1 = entrada.nextDouble();
        objAluno.setTrab1(trab1);
        
        System.out.print("Digite a nota do trabalho 2: ");
        trab2 = entrada.nextDouble();
        objAluno.setTrab2(trab2);
        
        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1 - Mostrar RA");
            System.out.println("2 - Média das Provas");
            System.out.println("3 - Média dos Trabalhos");
            System.out.println("4 - Média Final");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            
            menu = entrada.nextInt();
            
            switch (menu) {
                case 1:
                    System.out.println("RA: " + objAluno.getRa());
                    break;
                
                case 2:
                    System.out.println("Média das Provas: " + objAluno.calcMediaProva());
                    break;
                
                case 3:
                    System.out.println("Média dos Trabalhos: " + objAluno.calcMediaTrab());
                    break;
                    
                case 4:
                    System.out.println("Média Final: " + objAluno.calcMediaFinal());
                    break;
                
                case 0:
                    System.out.println("Encerrando...");
                    break;
                    
                default:
                    System.out.println("Opção inválida!");
            }
        } while (menu != 0);
        entrada.close();
    }
}
