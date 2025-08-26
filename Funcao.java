import java.util.Scanner;

public class Funcao {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o primeiro número ");
        int num1 = sc.nextInt();
        System.out.println("Digite o segundo número ");
        int num2 = sc.nextInt();

        System.out.println("Digite operador (+, -, *, /) ");
        String operador = sc.next();
        
        double re = calculadora(num1, num2, operador);
        System.out.println("resultado " + re);

    }

    public static double calculadora(int x, int y, String operador) {
        
        double resultado = 0;

        switch (operador) {
            case "+":
                resultado =  x + y;
                break;
            case "-":
                resultado = x - y;
                break;
            case "*":
                resultado = x * y;
                break;
            case "/":
                resultado = x / y;
                break;
            default:
        }
        return resultado;
    }

    

    
}