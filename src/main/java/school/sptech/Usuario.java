package school.sptech;

public class Usuario {
    private String nome;
    private Integer alertas_resolvidos;
    private Integer media;
    private String mediaConvertido = "";
    private Integer alertaMin;
    private String menorConvertido = "";
    private Integer alertaMax;
    private String maiorConvertido = "";

    public Usuario() {
    }

    public Usuario(String nome, Integer alertas_resolvidos, Integer media, Integer alertaMin, Integer alertaMax) {
        this.nome = nome;
        this.alertas_resolvidos = alertas_resolvidos;
        this.media = media;
        this.alertaMin = alertaMin;
        this.alertaMax = alertaMax;
    }

    public void converter(){
        Auxiliar aux = new Auxiliar();
        mediaConvertido = aux.converterHoras(media);
        menorConvertido = aux.converterHoras(alertaMin);
        maiorConvertido = aux.converterHoras(alertaMax);
    }

    public String getNome() {
        return nome;
    }

    public Integer getAlertas_resolvidos() {
        return alertas_resolvidos;
    }

    public Integer getMedia() {
        return media;
    }

    public Integer getAlertaMin() {
        return alertaMin;
    }

    public Integer getAlertaMax() {
        return alertaMax;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setAlertas_resolvidos(Integer alertas_resolvidos) {
        this.alertas_resolvidos = alertas_resolvidos;
    }

    public void setMedia(Integer media) {
        this.media = media;
    }

    public void setAlertaMin(Integer alertaMin) {
        this.alertaMin = alertaMin;
    }

    public void setAlertaMax(Integer alertaMax) {
        this.alertaMax = alertaMax;
    }

    public String getMediaConvertido() {
        return mediaConvertido;
    }

    public String getMenorConvertido() {
        return menorConvertido;
    }

    public String getMaiorConvertido() {
        return maiorConvertido;
    }

    @Override
    public String toString() {
        return "Usuario{" +
                "nome='" + nome + '\'' +
                ", alertas_resolvidos=" + alertas_resolvidos +
                ", media=" + media +
                ", mediaConvertido='" + mediaConvertido + '\'' +
                ", alertaMin=" + alertaMin +
                ", menorConvertido='" + menorConvertido + '\'' +
                ", alertaMax=" + alertaMax +
                ", maiorConvertido='" + maiorConvertido + '\'' +
                '}';
    }
}
