import java.io.BufferedReader;
import java.io.FileReader;

public class Transportadora implements ImportacaoArquivos {
    private EncomendaNormal[] encomendasNormais = new EncomendaNormal[1000];
    private EncomendaExpressa[] encomendasExpressas = new EncomendaExpressa[1000];
    private int totalNormais = 0;
    private int totalExpressas = 0;
    private double precoNormal;
    private double precoExpresso;

    @Override
    public void carregarConfiguracoes(String arqConfig) throws Exception {
        BufferedReader ler = new BufferedReader(new FileReader(arqConfig));
        String linhaLeitura;
        ler.readLine();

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
    public void importarDados(String arqDadosEntrada) throws Exception {
        BufferedReader ler = new BufferedReader(new FileReader(arqDadosEntrada));
        String linhaLeitura;
        ler.readLine();

        while ((linhaLeitura = ler.readLine()) != null) {
            String[] campos = linhaLeitura.split(";");

            if (campos[2].equals("EN")) {
                if (totalNormais < encomendasNormais.length) {
                    EncomendaNormal encomenda = new EncomendaNormal();
                    encomenda.setNroPedido(Integer.parseInt(campos[0]));
                    encomenda.setDataPostagem(campos[1]);
                    encomenda.setPeso(Double.parseDouble(campos[4].replace(",", ".")));
                    encomenda.setPrecoKg(precoNormal);
                    encomendasNormais[totalNormais] = encomenda;
                    totalNormais++;
                } else {
                    System.out.println("Limite de encomendas normais atingido!");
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
                    System.out.println("Limite de encomendas expressas atingido!");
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
