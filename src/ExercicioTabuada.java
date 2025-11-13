import java.util.Scanner;

public class ExercicioTabuada {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        //Pedir um número para o usuário
        System.out.println("Digite um número para ser exibido sua tabuada: ");
        int numeroEscolhido = scanner.nextInt();

        //Calcular a tabuada deste numero utilizando while, tabuada até x10
        int calculoTabuada = 1;
        System.out.println("Segue a tabuada do número " + numeroEscolhido);
        while (calculoTabuada <= 10) {
            System.out.println(numeroEscolhido + " x " + calculoTabuada + " = " + numeroEscolhido * calculoTabuada);
            calculoTabuada++;
        }

        //Criado menu repetitivo até selecionar a opção SAIR
        int escolhaMenu;
        do {
            System.out.println("\nDigite 1 para CONTINUAR\nDigite 2 para SAIR");
            escolhaMenu = scanner.nextInt();

            //Função do CONTINUAR
            if (escolhaMenu == 1) {
                System.out.println("Escreva algo para ser exibido no console:");
                String resetScanner = scanner.nextLine();
                String escritaContinuar = scanner.nextLine();
                System.out.println("Exibindo sua mensagem:\n" + escritaContinuar);
            }
        }while (escolhaMenu != 2);

        //Caso menu SAIR selecionado exibindo frase de despedida
        System.out.println("Obrigado por utilizar o nosso sistema, espero que tenha gostado!");
    }
}
