package app;

import model.*;
import service.GerenciadorExames;
import view.TelaPrincipal;

public class App {

    public static void main(String[] args) {

        System.out.println("INICIANDO SISTEMA...");

        GerenciadorExames ger = new GerenciadorExames();

        Paciente p1 = new Paciente("João Silva", "11111111111", "51999990000",
                true, new Data(10, 5, 1990));
        Paciente p2 = new Paciente("Carolina Costa", "22222222222", "51988889999",
                false, new Data(22, 8, 1985));
        Paciente p3 = new Paciente("Pedro Lima", "33333333333", "51977776666",
                true, new Data(7, 12, 1998));

        ger.adicionarPaciente(p1);
        ger.adicionarPaciente(p2);
        ger.adicionarPaciente(p3);

        ger.adicionar(new ExameSangue(
                p1, new Data(1, 11, 2025), 95.0));

        ger.adicionar(new ExameSangue(
                p2, new Data(2, 11, 2025), 110.0));

        ger.adicionar(new ExameUrina(
                p3, new Data(15, 10, 2025), 22.0));

        ger.adicionar(new ExameUrina(
                p1, new Data(18, 10, 2025), 18.5));

        new TelaPrincipal(ger);
    }
}
