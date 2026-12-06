public interface ImportacaoArquivos {
    void carregarConfiguracoes(String arqConfig) throws Exception;
    void importarDados(String arqDadosEntrada) throws Exception;
}
//essa é nossa interface