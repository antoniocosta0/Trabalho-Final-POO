package model;

public class Paciente {

    private String nome;
    private String cpf;
    private String telefone;
    private boolean sexo;        // true = masc & false = fem
    private Data dataNascimento;

    public Paciente(String nome, String cpf, String telefone, boolean sexo, Data dataNascimento) {
        this.nome = nome;
        this.cpf = cpf;
        this.telefone = telefone;
        this.sexo = sexo;
        this.dataNascimento = dataNascimento;
    }

    public String getNome() { 
        return nome;
    }
    
    public String getCpf() { 
        return cpf;
    }
    
    public String getTelefone() { 
        return telefone;
    }

    public boolean getSexo() { 
        return sexo;
    }

    public Data getDataNascimento() { 
        return dataNascimento;
    }

    @Override
    public String toString() {
        return nome + " (CPF: " + cpf + ")";
    }
}
