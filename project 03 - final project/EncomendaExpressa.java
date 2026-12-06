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

    @Override
    public double calcularFrete() {
        if (this.prazoDeEntrega <= 2) {
            return super.calcularFrete() * 1.25;
        }
        return super.calcularFrete();
    }
}
