public class EncomendaExpressa extends EncomendaNormal {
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
    @Override
    public double calcularFrete() {
        if (this.prazoDeEntrega <= 2) {
            return super.calcularFrete() * 1.25;
        } /*se o prazo de entrega for maior ou igual a 2 calculamos a taxa adicional de mais 1,25% por dia*/
        return super.calcularFrete();
    }
}
