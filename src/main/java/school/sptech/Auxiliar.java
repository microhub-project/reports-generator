package school.sptech;

public class Auxiliar {
    public String converterHoras(Integer horario){
        Integer hrs = 0;
        while (horario >= 60){
            hrs++;
            horario -= 60;
        }
        return doisNumeros(hrs) + ":" + doisNumeros(horario);
    }

    public String doisNumeros(Integer numero){
        if (numero >= 10) {
            return numero + "";
        }
        return "0" + numero;
    }

    public String removerEspaco(String nome){
        return nome.toLowerCase().replace(" ", "_");
    }
}
