import java.util.Scanner;

import Exceptions.ParametrosInvalidosException;

public class Contador {
    public static void main(String[] args) {
        Scanner terminal = new Scanner(System.in);
        System.out.print("Digite o primeiro número: ");
        int primeiroNumero = terminal.nextInt();
        System.out.print("Digite o segundo número: ");
        int segundoNumero = terminal.nextInt();
        try {
            contar(primeiroNumero, segundoNumero);
        } catch (ParametrosInvalidosException e) {
            System.out.println("Os parâmetros digitados são inválidos.");
        }
    }

    public static void contar(int primeiroNumero, int segundoNumero) throws ParametrosInvalidosException {
        if (primeiroNumero > segundoNumero) {
            throw new ParametrosInvalidosException();
        }

        int contagem = segundoNumero - primeiroNumero;

        for (int indice = 0; indice < contagem; indice++) {
            System.out.println(indice + 1);

        }
    }

}
