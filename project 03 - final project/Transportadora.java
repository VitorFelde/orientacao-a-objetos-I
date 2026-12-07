import java.io.BufferedReader;
import java.io.FileReader;

public class Transportadora implements ImportacaoArquivos {
    private EncomendaNormal[] encomendasNormais = new EncomendaNormal[1000];
    private EncomendaExpressa[] encomendasExpressas = new EncomendaExpressa[1000];
    //foi feito dessa forma pq foi solicitado no exercicio que cada um tenha 1000 posicoes, e seja do tipo da sua classe
    private int totalNormais = 0;
    private int totalExpressas = 0; //eles sao declarados 0, mas nunca serão declarados 0 dentro do importar dados, ja que nao queremos que os
    //dados importados anteriormente sejam apagados
    private double precoNormal;
    private double precoExpresso;

    @Override //aqui estamos sobrescrevendo o metodo carregar configurações que puxamos do importacao de arquivo, e declarando leitor
    //e fazendo a logica para dividir se uma encomenda é expressa ou normal

    //abre o arqConfig.csv para leitura, e pula a primeira linha de cabeçalho
    public void carregarConfiguracoes(String arqConfig) throws Exception {
        BufferedReader ler = new BufferedReader(new FileReader(arqConfig));
        String linhaLeitura;
        ler.readLine(); //aqui estamos pulando a primeira linha

        while ((linhaLeitura = ler.readLine()) != null) {
            String[] campos = linhaLeitura.split(";");

            if (campos[1].equals("EN")) {
                precoNormal = Double.parseDouble(campos[2].replace(",", "."));
            } else if (campos[1].equals("EE")) {
                precoExpresso = Double.parseDouble(campos[2].replace(",", "."));
            }
        }

        ler.close();
    }

    @Override
    //mesma coisa ali de cima, mas agora no metodo importar dados, onde estamos declarando um filereader
    public void importarDados(String arqDadosEntrada) throws Exception {
        BufferedReader ler = new BufferedReader(new FileReader(arqDadosEntrada));
        String linhaLeitura;
        ler.readLine(); //aqui também pulando a primeira linha

        while ((linhaLeitura = ler.readLine()) != null) {
            String[] campos = linhaLeitura.split(";");

            if (campos[2].equals("EN")) { //se a sigla for igual a en que é a sigla para encomendas normais, dai entrada na logica de ler os campos 
                //das encomendas normais
                if (totalNormais < encomendasNormais.length) { //se por acaso na hora da leitura, passar de 1000 objetos lidos, nao roda por causa dess
                    //verificação topj
                    EncomendaNormal encomenda = new EncomendaNormal(); //instanciando se entrar na condição e atribuindo os valores que vamos visualizar
                    encomenda.setNroPedido(Integer.parseInt(campos[0]));
                    encomenda.setDataPostagem(campos[1]);
                    encomenda.setPeso(Double.parseDouble(campos[4].replace(",", ".")));
                    encomenda.setPrecoKg(precoNormal);
                    encomendasNormais[totalNormais] = encomenda; //guarda as encomendas que salvamos acima no vetor de encomendasnormais na posicao
                    //total normais, que serve para termos o controle de qual posicao está, e qual a proxima 
                    totalNormais++; //dai aqui sempre que chega no fim do loop, vamos para a próxima posição
                } else {
                    System.out.println("Limite de encomendas normais atingido"); //se o usuario tentar importar mais arquivos do que o maximo permitido
                }
            } else if (campos[2].equals("EE")) {
                if (totalExpressas < encomendasExpressas.length) {
                    EncomendaExpressa encomenda = new EncomendaExpressa();
                    encomenda.setNroPedido(Integer.parseInt(campos[0]));
                    encomenda.setDataPostagem(campos[1]);
                    encomenda.setPrazoDeEntrega(Integer.parseInt(campos[3]));
                    encomenda.setPeso(Double.parseDouble(campos[4].replace(",", ".")));
                    encomenda.setPrecoKg(precoExpresso);
                    encomenda.setFoneContato(campos[5]);
                    encomendasExpressas[totalExpressas] = encomenda;
                    totalExpressas++;
                } else {
                    System.out.println("Limite de encomendas expressas atingido");
                }
            }
        }

        ler.close();
    }

    public void exibirNormais() {
        for (int i = 0; i < totalNormais; i++) {
            System.out.printf("Nro pedido: %d - Peso: %.2f - valor do frete: %.2f%n",
             encomendasNormais[i].getNroPedido(), encomendasNormais[i].getPeso(), encomendasNormais[i].calcularFrete());
        }
    }

    public void exibirExpressas() {
        for (int i = 0; i < totalExpressas; i++) {
            System.out.printf("Nro pedido: %d - Peso: %.2f - Valor do frete: %.2f%n",
             encomendasExpressas[i].getNroPedido(), encomendasExpressas[i].getPeso(), encomendasExpressas[i].calcularFrete());
        }
    }
}
