package service;

import model.Exame;
import model.Paciente;
import model.TipoExame;
import util.CalculaMediaExame;

import java.util.ArrayList;
import java.util.List;


public class GerenciadorExames {

    private List<Exame> exames;
    private List<Paciente> pacientes;

    public GerenciadorExames() {
        this.exames = new ArrayList<>();
        this.pacientes = new ArrayList<>();
    }

    public void adicionar(Exame e) {
        exames.add(e);
    }

    public boolean adicionarPaciente(Paciente p) {
        for (Paciente existente : pacientes) {
            if (existente.getCpf().equals(p.getCpf())) {
                return false; 
            }
        }
        pacientes.add(p);
        return true;
    }

    public Paciente buscarPorCpf(String cpf) {
        for (Paciente p : pacientes) {
            if (p.getCpf().equals(cpf)) {
                return p;
            }
        }
        return null;
    }

    public List<Exame> getExames() { 
        return exames; 
    }

    public List<Paciente> getPacientes() {
        return pacientes; 
    }

    public long contarPorTipo(TipoExame tipo) {
        return exames.stream()
                .filter(e -> e.getTipo() == tipo)
                .count();
    }

    public double somatorioPorTipo(TipoExame tipo) {
        return exames.stream()
                .filter(e -> e.getTipo() == tipo)
                .mapToDouble(Exame::getValorPrincipal)
                .sum();
    }

    public double media(CalculaMediaExame func) {

    return exames.stream()
            .mapToDouble(func::extrairValor)
            .filter(v -> v > 0)
            .average()
            .orElse(0.0);
}
    
}
