package school.sptech;

import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

import java.io.File;
import java.util.List;
import java.util.UUID;

public class Main {
    public static void main(String[] args) {
        ConexaoBanco c = new ConexaoBanco();
        DAO dao = new DAO(c.getJdbcTemplate());
        Auxiliar aux = new Auxiliar();
        Ambiente ambiente = new Ambiente();
        S3Provider s3Provider = new S3Provider();
        List<Empresa> emp = dao.listarEmpresas();
        S3Client s3Client = s3Provider.getS3Client();

        for (Empresa empresa : emp) {
            String nomeArquivo = "%s.pdf".formatted(aux.removerEspaco(empresa.getNome_fantasia()));

            System.out.println(empresa);
            List<Usuario> users = dao.listarUsuario(empresa.getUuid());
            for (Usuario user : users) {
                user.converter();
                System.out.println(user);
            }
            List<Instancia> inst = dao.listarInstancias(empresa.getUuid());
            for (Instancia i : inst) {
                i.converter();
                System.out.println(i);
            }

            GeradorHtml geradorHtml = new GeradorHtml();
            String html = geradorHtml.gerarHtmlRelatorioEstoque(users, inst, empresa.getNome_fantasia());
            ConversorPdf conversorPdf = new ConversorPdf();
            conversorPdf.converterHtmlParaPdf(html, nomeArquivo);

            String chaveS3 = "relatorios/%s.pdf".formatted(aux.removerEspaco(empresa.getNome_fantasia()));

            PutObjectRequest putObjectRequest = PutObjectRequest.builder()
                    .bucket("microhub-project-bucket")
                    .key(chaveS3)
                    .contentType("application/pdf")
                    .build();

            File arquivoPdf = new File(nomeArquivo);
            s3Client.putObject(putObjectRequest, RequestBody.fromFile(arquivoPdf));

            System.out.println(nomeArquivo + " enviado para o s3 com sucesso");

            try {
                java.nio.file.Files.deleteIfExists(arquivoPdf.toPath());
            } catch (java.io.IOException e) {
                e.getMessage();
            }
        }
    }
}