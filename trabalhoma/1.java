import java.util.Scanner;

public class exercício1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int idade;

        System.out.print("Digite sua idade: ");
        idade = sc.nextInt();

        if (idade <= 12 || idade >= 65) {
            System.out.println("Entrada gratuita");
        }
    }
}