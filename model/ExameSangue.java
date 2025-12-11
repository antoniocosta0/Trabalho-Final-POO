package model;

public class ExameSangue extends Exame {

    private double glicose;

    public ExameSangue(Paciente p, Data data, double glicose) {
        super(p, data, TipoExame.SANGUE);
        this.glicose = glicose;
    }

    @Override
    public double getValorPrincipal() {
        return glicose;
    }
}
