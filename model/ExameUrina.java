package model;

public class ExameUrina extends Exame {

    private double proteinas;

    public ExameUrina(Paciente p, Data data, double proteinas) {
        super(p, data, TipoExame.URINA);
        this.proteinas = proteinas;
    }

    @Override
    public double getValorPrincipal() {
        return proteinas;
    }
}
