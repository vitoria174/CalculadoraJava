import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        System.out.println("---Calculadora---");
        
        Scanner scan = new Scanner(System.in);
        
        String operacao = "=";
        int numero;
        int resultado = 0;
        Boolean repetidor = true;
        
        while (repetidor){
            System.out.println("Digite um numero: ");
            numero = scan.nextInt();
            System.out.println("Digite uma operacao[+, -, *, /]: ");
            operacao = scan.next();
            
            switch (operacao){
                case "+":
                    resultado += numero;
                    System.out.println("Resultado: "+resultado);
                    break;
                case "-":
                    resultado -= numero;
                    System.out.println("Resultado: "+resultado);
                    break;
                case "*":
                    resultado *= numero;
                    System.out.println("Resultado: "+resultado);
                    break;
                case "/":
                    resultado /= numero;
                    System.out.println("Resultado: "+resultado);
                    break;
            }
        }
    }
}
