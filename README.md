<img src="https://drive.google.com/thumbnail?id=1F9ZayTh5WS-dyqXuZ1eFlD7_pl5naQwv&sz=w1000" alt="Logo MicroHub" width="500">
 
# Reports Generator
 
## Sobre o projeto
 
O Reports Generator é uma aplicação Java que faz parte do projeto [MicroHub](https://github.com/microhub-project), funcionando como microsserviço de geração de relatórios. Seus três principais componentes são:
 
- Coleta de dados
- Geração do relatório
- Envio para o S3
 
### Coleta de dados
 
A aplicação se conecta ao **banco de dados** MySQL do MicroHub e, para **cada empresa cadastrada**, consulta os alertas **resolvidos no mês corrente**, gerando duas visões:
 
- **Funcionários:** nome, quantidade de alertas resolvidos, tempo médio de resolução, resolução mais curta e resolução mais longa. O resultado é ordenado do menor para o maior tempo médio;
- **Instâncias:** nome (ou endereço MAC, caso a instância não possua nome), tempo total fora do ar, total de alertas, alerta mais longo e componente mais afetado. O resultado é ordenado do maior para o menor tempo fora do ar.
 
Os tempos são calculados em minutos no banco e convertidos para o formato `HH:MM` antes de serem exibidos no relatório.
 
### Geração do relatório
 
Com os dados tratados, o [Thymeleaf](https://www.thymeleaf.org/) preenche o template `relatorio.html` (disponível em `src/main/resources/templates`) e a biblioteca [OpenHTMLtoPDF](https://github.com/danfickle/openhtmltopdf) converte o HTML resultante em um arquivo **PDF** no formato A4, com paginação. Um exemplo do resultado pode ser visto no arquivo [`example.pdf`](example.pdf).
 
### Envio para o S3
 
Cada PDF gerado é enviado ao bucket, no caminho `relatorios/{nome_da_empresa}.pdf`, onde o nome da empresa é convertido para minúsculas e os espaços são substituídos por `_` (exemplo: `Lon Lon Ranch` vira `relatorios/lon_lon_ranch.pdf`). Caso já exista um relatório da empresa, ele é **sobrescrito**. Após o envio, o arquivo local é removido.
 
### Agendamento
 
A geração dos relatórios é executada **assim que a aplicação é iniciada** e, depois, se repete **a cada 2 horas**. Caso ocorra algum erro durante um ciclo, ele é registrado no console e a aplicação tenta novamente no próximo ciclo.
 
## Tecnologias
 
- Java `21`
- Maven
- Spring JDBC + Apache Commons DBCP2 + MySQL Connector/J
- Thymeleaf
- OpenHTMLtoPDF (PDFBox)
- AWS SDK for Java v2 (S3)
- dotenv-java
 
## Como utilizar
 
Após clonar o repositório, siga os passos abaixo para utilizar o sistema:
 
**Pré-requisitos:**
- [JDK 21](https://adoptium.net/) ou superior;
- [Maven](https://maven.apache.org/install.html);
- Banco de dados `MySQL` do MicroHub em execução (porta `3306`);
- Um bucket S3 e credenciais da AWS com permissão de escrita (`s3:PutObject`) nele.
 
1. Caso não possua o banco de dados populado, acesse o [diretório database](https://github.com/microhub-project/web-application/tree/main/src/database) do sistema web e execute os arquivos `db.sql` e `data.sql`;
2. Na **raiz do projeto**, crie um arquivo `.env` com as credenciais da AWS:
```
AWS_ACCESS_KEY_ID=
AWS_SECRET_ACCESS_KEY=
AWS_SESSION_TOKEN=
```
   > O `AWS_SESSION_TOKEN` é opcional e deve ser preenchido apenas ao utilizar credenciais temporárias. O arquivo `.env` já está no `.gitignore`, **não o envie para o repositório**.
3. Verifique a conexão com o banco de dados na classe `ConexaoBanco.java` (`src/main/java/school/sptech`) e ajuste a URL, o usuário e a senha, caso necessário;
```java
basicDataSource.setUrl("jdbc:mysql://localhost:3306/microhub");
basicDataSource.setUsername("SEU_USUARIO");
basicDataSource.setPassword("SUA_SENHA");
```
4. Gere o arquivo `.jar` executando o comando abaixo;
```
mvn clean package
```
5. Execute a aplicação.
```
java -jar target/relatorios-microhub-1.0-SNAPSHOT.jar
```
 
> **Importante:** execute o comando do passo 5 a partir da **raiz do projeto**, pois é de lá que o arquivo `.env` é lido.
 
## Estrutura do projeto
 
```
reports-generator
├── example.pdf                       # Exemplo de relatório gerado
├── pom.xml
└── src/main
    ├── java/school/sptech
    │   ├── Main.java                 # Ponto de entrada e agendamento (a cada 2 horas)
    │   ├── TarefaRelatorio.java      # Fluxo completo: consulta, gera o PDF e envia ao S3
    │   ├── DAO.java                  # Consultas SQL (empresas, funcionários e instâncias)
    │   ├── ConexaoBanco.java         # Conexão com o MySQL
    │   ├── GeradorHtml.java          # Preenche o template com Thymeleaf
    │   ├── ConversorPdf.java         # Converte HTML em PDF
    │   ├── S3Provider.java           # Cliente do AWS S3
    │   ├── Ambiente.java             # Leitura do .env e configuração das credenciais AWS
    │   ├── Auxiliar.java             # Conversão de minutos para HH:MM e formatação de nomes
    │   └── Empresa / Usuario / Instancia.java   # Modelos de dados
    └── resources/templates
        └── relatorio.html            # Template do relatório
```
 
## Equipe MicroHub
 
- [Amanda Cardoso Reys](https://github.com/amandareys)
- [Andy Lin Araujo](https://github.com/Andylinaraujo)
- [Gabriel Matias da Palma](https://github.com/GabrielMatiasDaPalma)
- [Juan Oliveira Rodrigues](https://github.com/Juan-Oliveira-Rodrigues)
- [Lucas Raphael Garcia Quinália](https://github.com/lucasquinalia)
- [Yuri Aguilera Proença](https://github.com/aguilera-yuri)
 
