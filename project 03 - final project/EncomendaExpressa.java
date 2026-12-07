public class EncomendaExpressa extends EncomendaNormal { //aqui estamos fazendo a herança, assim como foi pedido no enunciado
    private int prazoDeEntrega;
    private String foneContato;
    
    public int getPrazoDeEntrega() {
        return prazoDeEntrega;
    }
    public void setPrazoDeEntrega(int prazoDeEntrega) {
        this.prazoDeEntrega = prazoDeEntrega;
    }
    public String getFoneContato() {
        return foneContato;
    }
    public void setFoneContato(String foneContato) {
        this.foneContato = foneContato;
    }

    //overiding significa que estamos trocando o comportamento do metodo filho, em relacao ao metodo pai que é o encomenda normal enesse caso
    //e estamos sobreescrevendo o metodo, pq o calculo para encomendas expressas é diferente do calculo para encomendas normais
    @Override //esse é o polimorfismo que foi solicitado no enunciado top
    public double calcularFrete() {
        if (this.prazoDeEntrega <= 2) {
            return super.calcularFrete() * 1.25;
        } /*se o prazo de entrega for menor ou igual a 2 calculamos a taxa adicional de sobre valor base do frete*/
        return super.calcularFrete();
    }
}
