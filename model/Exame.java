package model;

public abstract class Exame {

    private Paciente paciente;
    private Data data;
    private TipoExame tipo;

    public Exame(Paciente paciente, Data data, TipoExame tipo) {
        this.paciente = paciente;
        this.data = data;
        this.tipo = tipo;
    }

    public Paciente getPaciente() { 
        return paciente;
    }

    public Data getData() { 
        return data;
    }

    public TipoExame getTipo() { 
        return tipo;
    }

    public abstract double getValorPrincipal();

    @Override
    public String toString() {
        return tipo + " - " + paciente + " - " + data + " - " + getValorPrincipal();
    }
}
