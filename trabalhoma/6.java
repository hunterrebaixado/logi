import java.util.Scanner;

public class exercicio6 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int codigo;

        System.out.print("Digite um código: ");
        codigo = entrada.nextInt();

        switch (codigo) {
            case 1:
                System.out.println("Boné");
                break;

            case 2:
                System.out.println("Calça");
                break;

            default:
                System.out.println("Código inválido");
                break;
        }

        entrada.close();
    }
}