package procedural;
import java.util.Scanner;

public class Exemplo {
    public static void main(String [] args){

        Scanner sc = new Scanner(System.in);

        System.out.print("Qual é o Seu Nome ? ");
        String nome = sc.next();

        System.out.print("Qual é o Seu Salário Bruto ? ");
        Double salarioAtual = sc.nextDouble();

        sc.close();

        Double imposto = salarioAtual * 0.20;
        Double previdencia = salarioAtual * 0.10;
        Double salarioReal = salarioAtual - (imposto + previdencia); 

        System.out.print("Seu nome é " + nome + " E seu Salário Líquido é " + salarioReal);
    }
}