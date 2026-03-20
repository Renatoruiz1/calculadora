public class Calculadora {
    //Atributo
    double numero1;

    double numero2;

    double resultado;

    public void exibirResultado(){
        System.out.println("resultado =" + resultado);

    }
    public void somar(){
        resultado = numero1 + numero2;
    }
    //Metodo com retorno
    public  double subtrair(){
        return numero1 - numero2;
    }
    //Metodo com parâmetro
    public String exibir(double valor, String operacao){
        return operacao + " = " + valor;
    }
    //Metodo multiplicar e dividir
    public double multiplicar(double valor, String operacao){
    return numero1 * numero2;
    return operacao;
    }
}


