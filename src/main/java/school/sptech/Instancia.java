package school.sptech;

public class Instancia {
    private String nome;
    private Integer total;
    private String totalConvertido = "";
    private Integer alertas;
    private Integer maior;
    private String maiorConvertido = "";
    private String componente;

    public Instancia() {
    }

    public Instancia(String nome, Integer total, Integer alertas, Integer maior, String componente) {
        this.nome = nome;
        this.total = total;
        this.alertas = alertas;
        this.maior = maior;
        this.componente = componente;
    }

    public void converter(){
        Auxiliar aux = new Auxiliar();
        totalConvertido = aux.converterHoras(total);
        maiorConvertido = aux.converterHoras(maior);
    }

    public String getNome() {
        return nome;
    }

    public Integer getTotal() {
        return total;
    }

    public Integer getAlertas() {
        return alertas;
    }

    public Integer getMaior() {
        return maior;
    }

    public String getComponente() {
        return componente;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setTotal(Integer total) {
        this.total = total;
    }

    public void setAlertas(Integer alertas) {
        this.alertas = alertas;
    }

    public void setMaior(Integer maior) {
        this.maior = maior;
    }

    public void setComponente(String componente) {
        this.componente = componente;
    }

    public String getTotalConvertido() {
        return totalConvertido;
    }

    public String getMaiorConvertido() {
        return maiorConvertido;
    }

    @Override
    public String toString() {
        return "Instancia{" +
                "nome='" + nome + '\'' +
                ", total=" + total +
                ", totalConvertido='" + totalConvertido + '\'' +
                ", alertas=" + alertas +
                ", maior=" + maior +
                ", maiorConvertido='" + maiorConvertido + '\'' +
                ", componente='" + componente + '\'' +
                '}';
    }
}
