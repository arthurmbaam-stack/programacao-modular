import java.util.Scanner;
public class Main {
    public static void main(String[] args) throws Exception {
        Scanner entrada= new Scanner(System.in);
        String continuar="s";
        while (continuar.equalsIgnoreCase("s")){
            Bruxo bruxo = new Bruxo();
            System.out.println("Nome: ");
            bruxo.setNome(entrada.next());
            System.out.println("Idade: ");
            bruxo.setIdade(entrada.nextInt());
            System.out.println("Coragem (1 a 10)");
            bruxo.setCoragem(entrada.nextDouble());
            System.out.println("Ambição (1 a 10)");
            bruxo.setAmbicao(entrada.nextDouble());
            System.out.println("Inteligência (1 a 10)");
            bruxo.setInteligencia(entrada.nextDouble());
            System.out.println("Lealdade (1 a 10)");
            bruxo.setLealdade(entrada.nextDouble());
            bruxo.calcularCasa();
            bruxo.exibirInformacoes();
            System.out.print("Deseja continua (s/n): ");
            entrada.nextLine();
            continuar = entrada.nextLine();

        }
    }
}
