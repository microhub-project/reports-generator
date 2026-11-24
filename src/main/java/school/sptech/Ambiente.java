package school.sptech;

import io.github.cdimascio.dotenv.Dotenv;

public class Ambiente {

    private final Dotenv dotenv;

    public Ambiente() {
        this.dotenv = Dotenv.load();

        System.setProperty("aws.accessKeyId", get("AWS_ACCESS_KEY_ID"));
        System.setProperty("aws.secretAccessKey", get("AWS_SECRET_ACCESS_KEY"));

        String token = dotenv.get("AWS_SESSION_TOKEN");
        if (token != null && !token.isBlank()) {
            System.setProperty("aws.sessionToken", token);
        }
    }

    public String get(String chave) {
        String valor = dotenv.get(chave);
        if (valor == null || valor.isBlank()) {
            throw new IllegalStateException("Variável não encontrada no .env: " + chave);
        }
        return valor;
    }
}