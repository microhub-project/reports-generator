package school.sptech;

import software.amazon.awssdk.services.s3.S3Client;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) {
        ConexaoBanco c = new ConexaoBanco();
        DAO dao = new DAO(c.getJdbcTemplate());
        Auxiliar aux = new Auxiliar();
        Ambiente ambiente = new Ambiente();
        S3Provider s3Provider = new S3Provider();
        S3Client s3Client = s3Provider.getS3Client();

        ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();

        scheduler.scheduleAtFixedRate(
                new TarefaRelatorio(dao, aux, s3Client),
                0,
                2,
                TimeUnit.HOURS
        );

        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            System.out.println("Encerrando agendador...");
            scheduler.shutdown();
            try {
                scheduler.awaitTermination(10, TimeUnit.SECONDS);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }));
    }
}