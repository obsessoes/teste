import java.util.Random;
import java.util.Scanner;

public class Advinha {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random alet = new Random();

        System.out.println("Advinhe bobo ! ");
        int numb = alet.nextInt(10) + 1;

        while (true) {
            System.out.println("Digite seu numero ");
            String entrada = sc.nextLine();

            if(!entrada.matches("\\d+")){
                System.out.println("Digite apenas números :  ");
                continue;
            }

            int tentativa = Integer.parseInt(entrada);

            if (tentativa == numb) {
                System.out.println("acertou");
                break;
            } else if (tentativa<numb){
                System.out.println("Chute mais alto");
            }else {
                System.out.println("Chute mais baixo");

            }
        }
    }
}
