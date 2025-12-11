package util;

import model.Exame;
import model.TipoExame;
import model.Paciente;

public class CalculaMediaPorTipo implements CalculaMediaExame {

    private TipoExame tipo;
    private Paciente paciente;

    public CalculaMediaPorTipo(TipoExame tipo, Paciente paciente) {
        this.tipo = tipo;
        this.paciente = paciente;
    }

    @Override
    public double extrairValor(Exame e) {
        if (e.getTipo() == tipo && e.getPaciente().equals(paciente)) {
            return e.getValorPrincipal();
        }
        return 0.0;
    }
}

