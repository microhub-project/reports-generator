package school.sptech;

public class Empresa {
    private String nome_fantasia;
    private String uuid;

    public Empresa() {
    }

    public Empresa(String nome_fantasia, String uuid) {
        this.nome_fantasia = nome_fantasia;
        this.uuid = uuid;
    }

    public String getNome_fantasia() {
        return nome_fantasia;
    }

    public String getUuid() {
        return uuid;
    }

    public void setNome_fantasia(String nome_fantasia) {
        this.nome_fantasia = nome_fantasia;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    @Override
    public String toString() {
        return "Empresa{" +
                "nome_fantasia='" + nome_fantasia + '\'' +
                ", uuid='" + uuid + '\'' +
                '}';
    }
}
