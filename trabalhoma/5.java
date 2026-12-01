import java.util.Scanner;

public class exercicio5 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int codigo, quantidade;
        double valor = 0, total;

        System.out.print("Digite o código do produto: ");
        codigo = entrada.nextInt();

        System.out.print("Digite a quantidade desejada: ");
        quantidade = entrada.nextInt();

        switch (codigo) {
            case 1:
                valor = 50.00;
                break;

            case 2:
                valor = 80.00;
                break;

            case 3:
                valor = 150.00;
                break;

            default:
                System.out.println("Produto não encontrado");
                entrada.close();
                return;
        }

        total = valor * quantidade;

        System.out.println("Valor total da compra: R$ " + total);

        entrada.close();
    }
}