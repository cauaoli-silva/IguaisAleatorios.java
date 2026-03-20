import java.util.Random;

public class IguaisAleatorios {
    public static void main(String[] args) {
        Random random = new Random();
        int num1, num2;
        int tentativas = 0;

        do {
            num1 = random.nextInt(1000) + 1; 
            num2 = random.nextInt(1000) + 1; 
            tentativas++;
        } while (num1 != num2);

        System.out.printf("Após %d tentativas, os dois números gerados são iguais a %d%n", tentativas, num1);
        System.out.println("Criado por [caua]");
    }
    
}