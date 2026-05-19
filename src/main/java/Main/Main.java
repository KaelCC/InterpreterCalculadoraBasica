package Main;

import Model.*;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);

        System.out.println("=== CALCULADORA INTERPRETER ===");

        System.out.print("Ingrese el primer número: ");
        int num1 = sc.nextInt();

        System.out.print("Ingrese el segundo número: ");
        int num2 = sc.nextInt();

        System.out.println("Seleccione la operación:");
        System.out.println("+  Suma");
        System.out.println("-  Resta");
        System.out.println("*  Multiplicación");
        System.out.println("/  División");

        System.out.print("Operación: ");
        String operador = sc.next();

        Expression left = new NumberExpression(num1);
        Expression right = new NumberExpression(num2);

        Expression resultado = null;

        switch (operador) {

            case "+":
                resultado = new AddExpression(left, right);
                break;

            case "-":
                resultado = new SubtractExpression(left, right);
                break;

            case "*":
                resultado = new MultiplyExpression(left, right);
                break;

            case "/":
                resultado = new DivideExpression(left, right);
                break;

            default:
                System.out.println("Operación no válida");
                return;
        }

        System.out.println("Resultado: " + resultado.interpret());

        sc.close();
    }
}
