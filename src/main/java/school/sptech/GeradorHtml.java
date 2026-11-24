package school.sptech;

import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;
import org.thymeleaf.templatemode.TemplateMode;
import org.thymeleaf.templateresolver.ClassLoaderTemplateResolver;

import java.time.LocalDate;
import java.util.List;

public class GeradorHtml {

    private final TemplateEngine templateEngine;

    public GeradorHtml() {
        // Diz ao Thymeleaf onde procurar os templates: src/main/resources/templates/*.html
        ClassLoaderTemplateResolver resolver = new ClassLoaderTemplateResolver();
        resolver.setPrefix("templates/");
        resolver.setSuffix(".html");
        resolver.setTemplateMode(TemplateMode.HTML);
        resolver.setCharacterEncoding("UTF-8");

        templateEngine = new TemplateEngine();
        templateEngine.setTemplateResolver(resolver);
    }

    public String gerarHtmlRelatorioEstoque(List<Usuario> u, List<Instancia> i, String nomeEmp) {

        Context contexto = new Context();
        contexto.setVariable("usuarios", u);
        contexto.setVariable("instancias", i);
        contexto.setVariable("dataGeracao", LocalDate.now());
        contexto.setVariable("nomeEmp", nomeEmp);

        return templateEngine.process("relatorio", contexto);
    }
}
