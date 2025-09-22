import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

    
        System.out.print("Ingrese el lado del cuadrado: ");
        Integer lado = scanner.nextInt();
        Figura cuadrado = new Cuadrado(lado);

    
        System.out.print("Ingrese el radio del círculo: ");
        Integer radio = scanner.nextInt();
        Figura circulo = new Circulo(0, 0, radio); 

    
        System.out.println("Área del cuadrado: " + cuadrado.figura());
        System.out.println("Área del círculo: " + circulo.figura());

        scanner.close();
    }
}
