public interface ImportacaoArquivos {
    void carregarConfiguracoes(String arqConfig) throws Exception;
    void importarDados(String arqDadosEntrada) throws Exception;
}
/*essa é nossa interface
aqui basicamente padronizamos, ou seja, quem for implementar essa interface, vai ter que usar os dois metodos acima, de carregar configuracoes e 
de importar os dados*/