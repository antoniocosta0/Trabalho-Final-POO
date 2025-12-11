package model;

public class Data {

    private int dia;
    private int mes;
    private int ano;

    public Data(int dia, int mes, int ano) {
        setDia(dia);
        setMes(mes);
        setAno(ano);
    }

    public void setDia(int dia) {
        if (dia < 1 || dia > 31) {
            throw new IllegalArgumentException("Dia deve ser entre 1 e 31.");
        }
        this.dia = dia;
    }

    public void setMes(int mes) {
        if (mes < 1 || mes > 12) {
            throw new IllegalArgumentException("Mês deve ser entre 1 e 12.");
        }
        this.mes = mes;
    }

    public void setAno(int ano) {
        if (ano < 1000 || ano > 9999) {
            throw new IllegalArgumentException("Ano deve ter 4 dígitos.");
        }
        this.ano = ano;
    }

    public int getDia() { 
        return dia; 
    }

    public int getMes() { 
        return mes; 
    }

    public int getAno() { 
        return ano; 
    }

    // Formato DD/MM/AAAA
    @Override
    public String toString() {
        return String.format("%02d/%02d/%04d", dia, mes, ano);
    }
}
