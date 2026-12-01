import java.util.Scanner;

public class exercicio3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int idade;

        System.out.print("Digite sua idade: ");
        idade = sc.nextInt();

        if (idade <= 12) {
            System.out.println("Atendimento infantil");
        } else if (idade >= 13 && idade <= 59) {
            System.out.println("Atendimento adulto");
        } else if (idade >= 60) {
            System.out.println("Atendimento preferencial");
        }
    }
}