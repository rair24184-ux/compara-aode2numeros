import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner =new Scanner(System.in);

        System.out.printf("Digite um número: ");
        int numero1 = scanner.nextInt();

        System.out.printf("Digite outro número: ");
        int numero2 = scanner.nextInt();

        if (numero1 > numero2){

            System.out.println(numero1 + " é o maior número");
        }

        else if (numero1 == numero2){

            System.out.println("Os dois números são iguais. ");
        }
        else if (numero1 < numero2){

            System.out.println(numero2 + " é o maior número");
        }
        }
    }