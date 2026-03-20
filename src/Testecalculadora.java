
import java.util.Scanner;

public class Testecalculadora {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.println("Calculadora");
        Calculadora calculadora = new Calculadora();
        System.out.println("Digite o primeiro numero");
        calculadora.numero1 = leitor.nextDouble();
        System.out.println("Digite o segundo numero");
        calculadora.numero2 = leitor.nextDouble();
        calculadora.somar();
        System.out.println(calculadora.exibir(calculadora.resultado, "somar"));
        //System.out.println("Subtração =" + calculadora.subtrair);
        System.out.println("subtração =" + calculadora.subtrair());
        double sub = calculadora.subtrair();
        //System.out.println(sub);
        System.out.println(sub);
        System.out.println(calculadora.exibir(sub, "Subtração"));
        System.out.println(calculadora);
        System.out.println(calculadora.multiplicar(,"Multiplicação");
        double sub = calculadora.multiplicar();
        //System.out.println(calculadora.resultado.String "Multiplicação"));




    }
}
