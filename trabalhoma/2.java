import java.util.Scanner;

public class exercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double nota, frequencia;

        System.out.print("Digite a nota: ");
        nota = sc.nextDouble();

        System.out.print("Digite a frequencia (%): ");
        frequencia = sc.nextDouble();

        if (nota >= 7 && frequencia >= 75) {
            System.out.println("Aluno aprovado");
        } else {
            System.out.println("Aluno reprovado");
        }
    }
}