import java.util.Scanner;

public class media {
    static void main(String[] args) {
        Scanner scanner= new Scanner(System.in);
        double[]notas=new double[8];

        //Receber as notas
        System.out.println("Digite as notas do aluno:");
        for(int i=0;i<notas.length;i++){
            System.out.println("nota"+(i+1)+": ");
            notas[i]=scanner.nextDouble();
        }
        //Calcular a media bimestral
        double bimestral1=(notas[0]+notas[1])/2;
        double bimestral2=(notas[2]+notas[3])/2;
        double bimestral3=(notas[4]+notas[5])/2;
        double bimestral4=(notas[6]=notas[7])/2;

        //media semestral
        double semestre1=(bimestral1+bimestral2)/2;
        double semestre2=(bimestral3+bimestral4)/2;

        //media final
        double mediafinal=(semestre1+semestre2)/2;

        //exibir os resultados
        System.out.printf("1°bimestre:%.1f%n",bimestral1);
        System.out.printf("2°bimestre:%.1f%n",bimestral2);
        System.out.printf("1°semestre:%.1f%n", semestre1);
        System.out.println("                           ");
        System.out.printf("3°bimestre:%.1f%n",bimestral3);
        System.out.printf("4°bimestre:%.1f%n",bimestral4);
        System.out.printf("2°semestre:%.1f%n",semestre2);
        System.out.println("                             ");
        System.out.printf("mediafinal:%.1f%n",mediafinal);
        scanner.close();
    }
}

