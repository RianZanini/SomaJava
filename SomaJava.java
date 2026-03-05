import java.util.Scanner;
public class SomaJava {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int n, n2, result;
        System.out.print("Digite um numero inteiro: ");
        n = scanner.nextInt();

        System.out.print("Digite outro numero inteiro: ");
        n2 = scanner.nextInt();

        result = n + n2;

        System.out.println("A soma desses valores eh igual a " + result);
        scanner.close();
    }
}
