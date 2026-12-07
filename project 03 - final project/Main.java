import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Main {
    BufferedReader leitor = new BufferedReader(new InputStreamReader(System.in));
    Transportadora transportadora = new Transportadora();

    public static void main(String[] args) throws Exception{
        Main objeto = new Main();
        objeto.menu();
    }

    public void menu () throws Exception{
        System.out.println("Digite o nome do arquivo de configuracao: ");
        String arqConfig = leitor.readLine();
        transportadora.carregarConfiguracoes(arqConfig); //o nome do arquivo que o usuario digitar, se estiver certo, vai pegar as configurações que foram
        //feitas na classe transportadora

        int op;

        //se o nome do arquivo de configuração for digitado errado o programa fecha, e mostra as exceptions devido o throws exception que fizemos nas classes
        //mas se quisessemos fazer o tratamento para isso, teriamos que usar um try catch, fazendo com que o programa fique mostrando a pergunta, enquanto
        //o usuario nao escrever o nome esperado
        do {
            System.out.println("1) Importar arquivo de encomendas");
            System.out.println("2) Exibir a lista de encomendas Normais");
            System.out.println("3) Exibir a lista de encomendas Expressas");
            System.out.println("4) Sair do programa");
            System.out.println("Escolha uma das opções: ");
            op = Integer.parseInt(leitor.readLine());

            switch (op) {
                case 1:
                    System.out.println("Digite o nome do arquivo de encomendas: ");
                    String arqDados = leitor.readLine();
                    transportadora.importarDados(arqDados);
                break;
                case 2:
                    transportadora.exibirNormais();
                break;
                case 3:
                    transportadora.exibirExpressas();
                break;
                case 4:
                    System.out.println("Saindo do programa");
                break;

                default:
                    System.out.println("Escolha uma das opções válidas");
                break;
            }
        } while (op != 4);
    }
}
