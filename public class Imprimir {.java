public class Imprimir {
    public static void main(String[] args){
      Calculadora calc = new Calculadora();
      calc.somar();
      calc.subtrair();
      calc.multiplicar();


    }


public void somar(){
        int a = 10;
        int b = 20;
        int resultado = a + b;
        System.out.println("A soma de " + a + " e " + b + " é: " + resultado);
    }

    public void subtrair(){
        int a = 10;
        int b = 20;
        int resultado = a - b;
        System.out.println("A subtração de " + a + " e " + b +" é: " + resultado);
    }

    public void multiplicar(){
        int a = 10;
        int b = 20;
        int resultado = a * b;
        System.out.println("A multiplicação de " + a + " e " + b + " é: " + resultado);
    }
} 